import java.util.Scanner;
class ascii{
    char getcap(char s){
        int r = (int) s;
        if (r > 90){
            char c = (char) (r-32);
            return c;}
        return s; }}
class capital{
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        ascii as = new ascii();
        System.out.println("Enter a string");
        String  s1 = s.nextLine();
        String result = "";
        String ar[] = s1.split(" ");
        for(int i=0; i<ar.length; i++){
            char first = ar[i].charAt(0);
            char cap = as.getcap(first);
            result+=ar[i].replace(first, cap);
            result+=" ";
        }
        System.out.println(result);}}