package LearningThreads.threads.RaceCondition;
class Book{
    int seats=1;
    public synchronized void tickets(String name){

        if(seats>=1){
            System.out.println("seat booked for"+name);
            seats--;
        }else{
            System.out.println("no seats "+name);
        }
    }
}
public class BookMyShow {
    public static void main(String[] args)throws InterruptedException {
        Book b=new Book();
        Thread t1=new Thread(()->{
            b.tickets("Deepa");
        });
        Thread t2=new Thread(()->{
            b.tickets("Deeku");
        });
        t1.start();
        t2.start();
        t1.join();;
        t2.join();

    }
}
