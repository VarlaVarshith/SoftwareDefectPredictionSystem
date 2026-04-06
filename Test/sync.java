// write a java program to synchronization between multiple threads
class printer{
    synchronized  public void print(int n){
        for(int i=1; i<11; i++){
            System.out.println(n+ "*" + i + "=" + n*i);
        }}
}
class A extends Thread{
  printer a;
  A(printer p){
    a=p;
    a.print(5);
  }
}
class B extends Thread{
  printer a;
  B(printer p){
    a=p;
    a.print(100);
  }
}
class threadsync {
    public static void main(String args[]){
        printer p1 = new printer();
        A ob1 = new A(p1);
        B ob2 = new B(p1);
        ob1.start();
        ob2.start();
    }
}