import java.util.Scanner;

public class duplicate {
    public static void main(String[] args) {
        Scanner read=new Scanner(System.in);

        int testcases=read.nextInt();

        for (int t = 0; t < testcases; t++){

            int arrlength= read.nextInt();

            int[] arr=new int[arrlength];

            for (int i = 0; i < arrlength; i++) {
                arr[i]= read.nextInt();
            }

            int ans=0;

            for (int i = 0; i < arr.length; i++){
                for (int j = i + 1; j < arr.length; j++){
                    if (arr[i]==arr[j])
                        ans=arr[i];
                }
            }

            System.out.println(ans);
        }
    }
}
