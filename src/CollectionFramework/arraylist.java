package CollectionFramework;
import java.util.ArrayList;
public class arraylist {
   public static void main(String[] args) {
        ArrayList<String> list=new ArrayList<>();
        //add
       list.add("Peddi");
       list.add("18 pages");
       list.add("TholiPrema");
       list.add("Seetha ramam");
       list.add("kaleja");
       //print
       for(String s:list){
           System.out.println(s);
       }
       //delete
       list.remove(2);
       //update
       list.set(3,"saripodha sanivaram");
       System.out.println(list);
    }
}
