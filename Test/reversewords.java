import java.util.Scanner;

public class reversewords {
   public static void main(String[] args) {
    System.out.println("Enter a string");
    Scanner sc = new Scanner(System.in);
    String  s = sc.nextLine();
    String a[] = s.split(" ");
    for(int i=(a.length-1); i>=0; i--){
        System.out.print(a[i]+" ");
    }
   } 
}
