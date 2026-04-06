import java.util.Scanner;

public class anagrams {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first string");
        String  s1 = sc.nextLine().toLowerCase();
        System.out.println("Enter second string");
        String  s2 = sc.nextLine().toLowerCase();
        int count=0;
        for(int i=0; i<s1.length(); i++){
            for(int j=0; j<s2.length(); j++){
                if (s1.charAt(i)==s2.charAt(j))
                count+=1;
            }
        }
        if (count == s1.length())
        System.out.println("Anagram");
        else
        System.out.println("Not Anagram");}}
