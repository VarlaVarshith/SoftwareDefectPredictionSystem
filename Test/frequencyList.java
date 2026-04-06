import java.util.*;

class FrequencyInList {
    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<String>();
        list.add("Geeks");
        list.add("for");
        list.add("Geeks");

        Set<String> st = new HashSet<String>(list);
        for (int i=0; i<list.size(); i++)
            System.out.println(list.get(i) + ": " + Collections.frequency(list, list.get(i)));
    }
}