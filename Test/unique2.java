import java.util.Scanner;
public class unique2 {
    public static void main(String[] args) {
        Scanner read=new Scanner(System.in);
        int testcases=read.nextInt();
        for (int t = 0; t < testcases; t++){
            int arrlength= read.nextInt();
            int[] arr=new int[arrlength];
            for (int i = 0; i < arr.length; i++) {
                arr[i]= read.nextInt();
            }
            int status;

            for (int i = 0; i < arr.length; i++){
                status=0;
                for (int j = 0; j < arr.length; j++){
                    if (arr[i]==arr[j] && i!=j)
                    {
                        status=1;
                        break;
                    }

                }
                if (status==0){
                    System.out.println(arr[i]);
                    break;
                }
            }
        }
    }
}
