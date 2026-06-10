package LearningThreads.threads.basics;

public class BasicThread  extends Thread{
        @Override
        public void run() {
            for (int i = 1; i <= 3; i++) {
                try {
                    Thread.sleep(2000);
                    System.out.println(i + "iam new thread");
                } catch (InterruptedException e) {
                    System.out.println(e.getMessage());
                }

            }
        }
}
