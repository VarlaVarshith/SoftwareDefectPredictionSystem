import java.util.Scanner;

public class pairs {
    public static void main(String[] args) {

        Scanner read=new Scanner(System.in);

        int testcases= read.nextInt();

        for (int t = 0; t <testcases; t++) {
            int arrlength= read.nextInt();
            int[] arr=new int[arrlength];
            for (int k = 0; k < arrlength; k++) {
                arr[k]= read.nextInt();
            }
            int sum= read.nextInt();

            int count = 0;

            for (int i = 0; i < arr.length; i++){
                for (int j = i + 1; j < arr.length; j++){
                    if ((arr[i] + arr[j]) == sum)
                        count++;
                }
            }
            System.out.println(count);
        }
    }
}
