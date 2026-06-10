package LearningThreads.threads.basics;

public class Main {
    public static void main(String[] args)throws InterruptedException {
        System.out.println("The creation of Thread");
       BasicThread t=new BasicThread();
       t.start();
        for (int i = 1; i <=3 ; i++) {
            t.join();
            System.out.println(i);

        }
    }
}


