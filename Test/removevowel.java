import java.util.Scanner;

public class removevowel {
    public static void main(String[] args) {
        char[] a = {'a', 'e', 'i', 'o', 'u', 'A', 'E', 'I', 'O', 'U'};
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string");
        String  s = sc.nextLine();
        for (int i=0; i<s.length(); i++){
            int flag =0;
            for(int j=0; j<a.length; j++){
                if(s.charAt(i)==a[j]){
                    flag=1;
                    break;
                }
            }
            if(flag==0){
                System.out.print(s.charAt(i));
            }else{
                flag=1;
            }
        }
    }
}
