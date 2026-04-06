import java.util.*;

class Mainer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        String lrg = subr(input);
        System.out.println(lrg);
    }
    static String subr(String input) {
        int length = input.length();
        String lrg = "";
        for (int i = 0; i < length / 2; i++) {
            String s1 = input.substring(0, i + 1);
            String s2 = input.substring(length - (i + 1));
            if (s1.equals(s2)) { 
                lrg = s1;
            }
        }
        return lrg;
    }
}