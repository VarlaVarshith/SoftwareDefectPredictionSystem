import java.util.*;

class MaxMinInList {
    public static void main(String[] args) {
        ArrayList<String> list=new ArrayList<String>();
        Scanner read=new Scanner(System.in);
        String ele;
        System.out.println("Enter the Number of Elements");
        int numOfElements= read.nextInt();
        System.out.println("Enter Elements");
        for (int i = 0; i < numOfElements; i++) {
            ele= read.next();
            list.add(ele);
        }
        TreeSet<String> slist=new TreeSet<String>();
        slist.addAll(list);
        System.out.println("Min Value "+slist.first());
        System.out.println("Max Value "+slist.last());
    }
}