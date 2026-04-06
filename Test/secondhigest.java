import java.util.Scanner;
public class secondhigest {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a string");
    String s = sc.nextLine();
    char[] ch=s.toCharArray();
    int max=0;
    int max2=0;
    char m2='a';
    for(int i=0; i<s.length(); i++){
        int c=0;
        for(int j=0; j<s.length(); j++){
            if (ch[i]==ch[j]){
                c+=1;
            }}
        if(c>max){
            max=c;
        }else if (c > max2 && c < max ){
            max2=c;
            m2=ch[i];}
}    
System.out.println(m2);
}}