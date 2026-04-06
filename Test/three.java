import java.util.Scanner;
public class three {
    public static void main(String[] args) {
        Scanner read=new Scanner(System.in);
        int testcases=read.nextInt();
        for (int t = 0; t < testcases; t++) {
            int arrlength= read.nextInt();
            int[] arr=new int[arrlength];
            for (int l = 0; l < arrlength; l++) {
                arr[l]= read.nextInt();
            }
            int sum= read.nextInt();

            int count = 0;

            for (int i = 0; i < arrlength - 2; i++) {

                for (int j = i + 1; j < arrlength - 1; j++) {

                    for (int k = j + 1; k < arrlength; k++) {
                        if (arr[i] + arr[j] + arr[k] == sum) {
                            count++;
                        }
                    }
                }
            }
            System.out.println(count);
        }
    }
}
