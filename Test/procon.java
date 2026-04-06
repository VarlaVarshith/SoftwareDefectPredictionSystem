class Value{
    static int value=10;
}

class Producer extends Thread{
    public void run() {
        for (int i = 0; i < 10; i++) {
            Value.value+=1;
            System.out.println("Producer is producing "+Value.value);
        }
    }
}

class Consumer extends Thread{
    public void run() {
        for (int i = 0; i < 10; i++) {
            Value.value-=1;
            System.out.println("Consumer is consuming "+Value.value);
        }
    }
}

class ProCon {
    public static void main(String[] args) {

        System.out.println("Initial Value = "+Value.value);

        Producer producer=new Producer();
        Consumer consumer=new Consumer();

        producer.start();
        consumer.start();
    }
}