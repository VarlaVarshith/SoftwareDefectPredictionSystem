class hello{
    void printer(){
        System.out.println("Hello");
    }
}

public class test{
    public static void main(String args[]){
        hello h = new hello();
        h.printer();
    }
}