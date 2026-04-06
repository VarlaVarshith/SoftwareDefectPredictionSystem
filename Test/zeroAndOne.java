import java.util.Scanner;
public class zeroAndOne {
    public static void main(String[] args) {
        Scanner read=new Scanner(System.in);
        int testcases=read.nextInt();
        for (int t = 0; t < testcases; t++) {
            int arrlength= read.nextInt();
            int[] arr=new int[arrlength];
            int zeroCount=0;
            for (int i = 0; i < arrlength; i++) {
                arr[i]= read.nextInt();
                if (arr[i]==0)
                    zeroCount++;
            }
            for (int i = 0; i < arrlength; i++) {
                if (zeroCount>0)
                {
                    arr[i]=0;
                    zeroCount--;
                }
                else
                    arr[i]=1;
            }

            for (int i = 0; i < arrlength; i++) {
                System.out.print(arr[i]);
            }
            System.out.println();
        }
    }
}
