import java.util.Scanner;

class CountSmaller {
    public static void main(String[] args) {

        Scanner read=new Scanner(System.in);
        System.out.println("Enter the Size of the Array");
        int len= read.nextInt();

        int[] arr=new int[len];

        int i,j,count;

        //to read an array
        for (i = 0; i < len; i++)
            arr[i]= read.nextInt();

        for (i = 0; i < len; i++) {
            count=0;
            for ( j = i + 1; j < len; j++) {
                if (arr[j] < arr[i])
                    count++;
            }
            System.out.print(count+ " ");
        }

    }
}