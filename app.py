import streamlit as st
import pandas as pd
import subprocess
import os
import pickle
import matplotlib.pyplot as plt
import numpy as np
import ast
import re

st.set_page_config(
    page_title="Software Defect Prediction System",
    page_icon="🐞",
    layout="wide"
)

JAVA_HOME = r"C:\Program Files\Java\jdk-26"
JAVAC = os.path.join(JAVA_HOME, "bin", "javac.exe")
JAVA = os.path.join(JAVA_HOME, "bin", "java.exe")

CK_JAR = "ck-0.7.1-SNAPSHOT-jar-with-dependencies.jar"
JAVA_FILE = "ExtractMetrics.java"
JAVA_CLASS = "ExtractMetrics"

FULL_FEATURES = [
    "wmc", "dit", "noc", "cbo", "rfc", "lcom",
    "ca", "ce", "npm", "lcom3", "loc",
    "dam", "moa", "mfa", "cam", "ic",
    "cbm", "amc", "max_cc", "avg_cc"
]


def risk_category(prob):
    if prob < 0.05: return "VERY LOW"
    elif prob < 0.15: return "LOW"
    elif prob < 0.20: return "MODERATE"
    elif prob < 0.25: return "ELEVATED"
    elif prob < 0.30: return "HIGH"
    elif prob < 0.35: return "CRITICAL"
    else: return "CERTAIN BUGGY"

RISK_COLORS = {
    "VERY LOW": "#C8E6C9",
    "LOW": "#AED581",
    "MODERATE": "#AED581",
    "ELEVATED": "#FFE082",
    "HIGH": "#FF5252",
    "CRITICAL": "#E53935",
    "CERTAIN BUGGY": "#B71C1C"
}


def analyze_java_file(filepath):
    """Analyze a Java file and return list of detected issues with line numbers."""
    issues = []
    try:
        with open(filepath, "r", encoding="utf-8", errors="ignore") as f:
            lines = f.readlines()

        for i, line in enumerate(lines, start=1):
            stripped = line.strip()

            # 1. Empty catch block
            if re.search(r'catch\s*\(.*\)\s*\{?\s*\}', stripped):
                issues.append({
                    "Line": i,
                    "Bug Type": "Empty Catch Block",
                    "Severity": "HIGH",
                    "Description": "Exception is caught but ignored. This hides errors.",
                    "Code": stripped
                })

            # 2. Null check missing - direct method call on potential null
            if re.search(r'=\s*null\s*;', stripped):
                issues.append({
                    "Line": i,
                    "Bug Type": "Null Assignment",
                    "Severity": "MODERATE",
                    "Description": "Variable assigned null. May cause NullPointerException if used without null check.",
                    "Code": stripped
                })

            # 3. System.exit() usage
            if 'System.exit(' in stripped:
                issues.append({
                    "Line": i,
                    "Bug Type": "System.exit() Usage",
                    "Severity": "HIGH",
                    "Description": "System.exit() terminates the JVM abruptly. Avoid in production code.",
                    "Code": stripped
                })

            # 4. printStackTrace
            if 'printStackTrace()' in stripped:
                issues.append({
                    "Line": i,
                    "Bug Type": "printStackTrace() Usage",
                    "Severity": "MODERATE",
                    "Description": "Use a proper logger instead of printStackTrace().",
                    "Code": stripped
                })

            # 5. == for String comparison
            if re.search(r'".*"\s*==\s*|==\s*".*"', stripped):
                issues.append({
                    "Line": i,
                    "Bug Type": "String Comparison with ==",
                    "Severity": "HIGH",
                    "Description": "Use .equals() to compare Strings, not ==. This may cause unexpected results.",
                    "Code": stripped
                })

            # 6. Magic numbers
            if re.search(r'\b(?<!\.)\d{3,}\b', stripped) and not stripped.startswith("//"):
                issues.append({
                    "Line": i,
                    "Bug Type": "Magic Number",
                    "Severity": "LOW",
                    "Description": "Hard-coded number found. Use named constants for better readability.",
                    "Code": stripped
                })

            # 7. TODO/FIXME comments
            if re.search(r'//\s*(TODO|FIXME|HACK|XXX)', stripped, re.IGNORECASE):
                issues.append({
                    "Line": i,
                    "Bug Type": "Unresolved TODO/FIXME",
                    "Severity": "LOW",
                    "Description": "Unfinished or known problematic code marked by developer.",
                    "Code": stripped
                })

            # 8. Very long lines
            if len(line.rstrip()) > 150:
                issues.append({
                    "Line": i,
                    "Bug Type": "Long Line",
                    "Severity": "LOW",
                    "Description": f"Line is {len(line.rstrip())} characters long. Keep lines under 150 chars.",
                    "Code": stripped[:80] + "..."
                })

            # 9. Hardcoded IP/URL
            if re.search(r'\b\d{1,3}\.\d{1,3}\.\d{1,3}\.\d{1,3}\b', stripped):
                issues.append({
                    "Line": i,
                    "Bug Type": "Hardcoded IP Address",
                    "Severity": "HIGH",
                    "Description": "Hardcoded IP address found. Use configuration files instead.",
                    "Code": stripped
                })

            # 10. Division without zero check
            if re.search(r'/\s*[a-zA-Z_][a-zA-Z0-9_]*\s*[;)\],]', stripped) and 'http' not in stripped:
                if '==' not in stripped and 'if' not in stripped:
                    issues.append({
                        "Line": i,
                        "Bug Type": "Possible Division by Zero",
                        "Severity": "MODERATE",
                        "Description": "Division by variable without zero check. May cause ArithmeticException.",
                        "Code": stripped
                    })

    except Exception as e:
        issues.append({
            "Line": 0,
            "Bug Type": "File Read Error",
            "Severity": "HIGH",
            "Description": str(e),
            "Code": ""
        })

    return issues


def find_java_file(src_path, class_name):
    """Find the actual .java file for a given class name."""
    simple_name = class_name.split(".")[-1]
    for root, dirs, files in os.walk(src_path):
        for file in files:
            if file == f"{simple_name}.java":
                return os.path.join(root, file)
    return None


@st.cache_resource
def load_artifacts():
    models = {
        "Random Forest": pickle.load(open("models/software_defect_model.pkl", "rb")),
        "Logistic Regression": pickle.load(open("models/logistic_model.pkl", "rb")),
        "SVM": pickle.load(open("models/svm_model.pkl", "rb"))
    }
    scaler = pickle.load(open("models/scaler.pkl", "rb"))
    pca = pickle.load(open("models/pca.pkl", "rb"))
    means = pd.read_pickle("models/feature_means.pkl")
    return models, scaler, pca, means

models, scaler, pca, feature_means = load_artifacts()


st.title("🐞 Software Defect Prediction System")

st.markdown("""
**Static Analysis + Machine Learning based Defect Risk Assessment**

This system extracts object-oriented metrics from Java source code and
evaluates defect risk using **multiple trained ML models**.
""")

st.divider()

src_path = st.text_input(
    "Enter Java Project `src` Directory",
    placeholder="E:/MyJavaProject/src"
)

run_btn = st.button("Run Defect Prediction")

if run_btn:

    if not os.path.isdir(src_path):
        st.error("Invalid source directory")
        st.stop()

    status = st.empty()

    status.info("Compiling Java metrics extractor...")
    subprocess.run([JAVAC, "-cp", CK_JAR, JAVA_FILE], check=True)

    status.info("Extracting CK metrics from Java source code...")
    subprocess.run([JAVA, "-cp", f".;{CK_JAR}", JAVA_CLASS, src_path], check=True)
    status.success("Metric extraction completed")

    df = pd.read_csv("class_metrics.csv")
    st.subheader("Extracted CK Metrics")
    st.dataframe(df, use_container_width=True)

    status.info("Filling missing PROMISE metrics...")
    for f in FULL_FEATURES:
        if f not in df.columns:
            df[f] = feature_means[f]

    st.subheader("Complete Metric Set")
    st.dataframe(df, use_container_width=True)

    status.info("Applying scaler and PCA...")
    X = df[FULL_FEATURES]
    X_scaled = scaler.transform(X)
    X_pca = pca.transform(X_scaled)

    status.info("Running predictions across models...")

    comparison = []
    for name, model in models.items():
        probs = model.predict_proba(X_pca)[:, 1]
        avg_prob = np.mean(probs)
        comparison.append({
            "Model": name,
            "Average Bug Probability": avg_prob
        })

    comp_df = pd.DataFrame(comparison)

    st.subheader("Model Comparison (Average Risk)")
    st.dataframe(comp_df, use_container_width=True)

    fig, ax = plt.subplots()
    ax.bar(comp_df["Model"], comp_df["Average Bug Probability"])
    ax.set_ylabel("Average Bug Probability")
    ax.set_ylim(0, 1)
    st.pyplot(fig)

    primary_model = models["Random Forest"]
    probs = primary_model.predict_proba(X_pca)[:, 1]

    result_df = pd.DataFrame({
        "Class": df["class"],
        "Bug Probability": probs,
        "Risk Category": [risk_category(p) for p in probs]
    })

    st.subheader("Risk Category Distribution")
    risk_counts = result_df["Risk Category"].value_counts()
    fig_bar, ax_bar = plt.subplots()
    ax_bar.bar(
        risk_counts.index,
        risk_counts.values,
        color=[RISK_COLORS[r] for r in risk_counts.index]
    )
    ax_bar.set_xlabel("Risk Category")
    ax_bar.set_ylabel("Number of Classes")
    plt.xticks(rotation=30)
    st.pyplot(fig_bar)

    st.subheader("Buggy vs Non-Buggy Distribution")
    result_df["Buggy Label"] = result_df["Risk Category"].apply(
        lambda x: "Buggy" if x in ["HIGH", "CRITICAL", "CERTAIN BUGGY"] else "Non-Buggy"
    )
    buggy_counts = result_df["Buggy Label"].value_counts()
    fig_pie, ax_pie = plt.subplots()
    ax_pie.pie(
        buggy_counts.values,
        labels=buggy_counts.index,
        autopct="%1.1f%%",
        startangle=90,
        colors=["#E53935", "#81C784"]
    )
    ax_pie.axis("equal")
    st.pyplot(fig_pie)

    st.subheader("Defect Risk Assessment (Final Output)")
    def highlight(row):
        return [f"background-color: {RISK_COLORS[row['Risk Category']]}"] * len(row)
    st.dataframe(
        result_df.style.apply(highlight, axis=1),
        use_container_width=True
    )

    st.subheader("Risk-Aware Visualization")
    fig2, ax2 = plt.subplots()
    ax2.bar(
        result_df["Class"],
        result_df["Bug Probability"],
        color=[RISK_COLORS[r] for r in result_df["Risk Category"]]
    )
    ax2.axhline(0.30, linestyle="--", color="black", label="High Risk Threshold")
    ax2.set_ylim(0, 1)
    ax2.set_ylabel("Bug Probability")
    ax2.legend()
    plt.xticks(rotation=45)
    st.pyplot(fig2)

    # ─────────────────────────────────────────────
    # NEW SECTION: Bug Detection in High-Risk Classes
    # ─────────────────────────────────────────────
    st.divider()
    st.subheader("🔍 Bug Detection in High-Risk Classes")
    st.markdown("Scanning HIGH, CRITICAL and CERTAIN BUGGY classes for specific code issues...")

    high_risk = result_df[result_df["Risk Category"].isin(["HIGH", "CRITICAL", "CERTAIN BUGGY"])]

    if high_risk.empty:
        st.success("✅ No HIGH or CRITICAL risk classes found! Your code looks clean.")
    else:
        all_bugs = []

        for _, row in high_risk.iterrows():
            class_name = row["Class"]
            java_file = find_java_file(src_path, class_name)

            if java_file:
                bugs = analyze_java_file(java_file)
                for bug in bugs:
                    bug["Class"] = class_name
                    bug["File"] = java_file
                    all_bugs.append(bug)

        if all_bugs:
            bugs_df = pd.DataFrame(all_bugs)[["Class", "File", "Line", "Bug Type", "Severity", "Description", "Code"]]

            # Summary counts
            total = len(bugs_df)
            high_count = len(bugs_df[bugs_df["Severity"] == "HIGH"])
            mod_count = len(bugs_df[bugs_df["Severity"] == "MODERATE"])
            low_count = len(bugs_df[bugs_df["Severity"] == "LOW"])

            col1, col2, col3, col4 = st.columns(4)
            col1.metric("Total Issues Found", total)
            col2.metric("🔴 HIGH Severity", high_count)
            col3.metric("🟠 MODERATE", mod_count)
            col4.metric("🟡 LOW", low_count)

            # Color code by severity
            def highlight_severity(row):
                colors = {
                    "HIGH": "background-color: #FF5252",
                    "MODERATE": "background-color: #FFE082",
                    "LOW": "background-color: #AED581"
                }
                return [colors.get(row["Severity"], "")] * len(row)

            st.dataframe(
                bugs_df.style.apply(highlight_severity, axis=1),
                use_container_width=True
            )

            # Bug type distribution chart
            st.subheader("Bug Type Distribution")
            bug_type_counts = bugs_df["Bug Type"].value_counts()
            fig_bugs, ax_bugs = plt.subplots()
            ax_bugs.barh(bug_type_counts.index, bug_type_counts.values, color="#FF5252")
            ax_bugs.set_xlabel("Number of Occurrences")
            plt.tight_layout()
            st.pyplot(fig_bugs)

            # Per-class breakdown
            st.subheader("Issues per Class")
            for class_name in bugs_df["Class"].unique():
                class_bugs = bugs_df[bugs_df["Class"] == class_name]
                with st.expander(f"📄 {class_name} — {len(class_bugs)} issue(s) found"):
                    st.dataframe(
                        class_bugs[["Line", "Bug Type", "Severity", "Description", "Code"]].style.apply(highlight_severity, axis=1),
                        use_container_width=True
                    )
        else:
            st.success("✅ No specific code issues detected in high-risk classes.")

    with st.expander("Backend Execution Details"):
        st.write("• CK static analysis on Java source code")
        st.write("• Mean imputation for missing PROMISE metrics")
        st.write("• Feature scaling and PCA")
        st.write("• Multi-model probability estimation")
        st.write("• Risk categorization using threshold bins")
        st.write("• Static code pattern analysis on HIGH/CRITICAL classes")

st.divider()
st.caption("Software Defect Prediction using Static Metrics and Machine Learning")
