import com.github.mauricioaniche.ck.CK;
import com.github.mauricioaniche.ck.CKClassResult;
import com.github.mauricioaniche.ck.CKNotifier;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;

public class ExtractMetrics {

    public static void main(String[] args) throws IOException {

        if (args.length == 0) {
            System.out.println("Usage: java ExtractMetrics <src_path>");
            return;
        }

        Path sourcePath = Paths.get(args[0]);

        FileWriter writer = new FileWriter("class_metrics.csv");

        writer.append("class,wmc,dit,noc,cbo,rfc,lcom,loc\n");

        CK ck = new CK();

        ck.calculate(sourcePath, new CKNotifier() {

            @Override
            public void notify(CKClassResult c) {

                try {
                    writer.append(c.getClassName()).append(",")
                          .append(String.valueOf(c.getWmc())).append(",")
                          .append(String.valueOf(c.getDit())).append(",")
                          .append(String.valueOf(c.getNoc())).append(",")
                          .append(String.valueOf(c.getCbo())).append(",")
                          .append(String.valueOf(c.getRfc())).append(",")
                          .append(String.valueOf(c.getLcom())).append(",")
                          .append(String.valueOf(c.getLoc()))
                          .append("\n");

                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        });

        writer.close();
        System.out.println("Metrics extracted successfully.");
    }
}
