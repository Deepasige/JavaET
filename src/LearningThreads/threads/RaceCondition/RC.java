package LearningThreads.threads.RaceCondition;
class MyRC {
    int count;

    public synchronized void increment() {
      //  System.out.println("increment of race");
        //  synchronized (this);
        count++;
    }
}
    public class RC{
    public static void main(String[] args)throws InterruptedException {
        MyRC r=new MyRC();
        Thread t1=new Thread(()->
        {
            for(int i=1;i<=1000;i++)
            {
                r.increment();
            }
        });Thread t2=new Thread(()->
        {
            for(int i=1;i<=1000;i++)
            {
                r.increment();
            }
        });
        t1.start();
        t2.start();
    t1.join();
    t2.join();
        System.out.println(r.count);
    }
}
