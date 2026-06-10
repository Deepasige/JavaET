package generics.project;
import java.util.List;
public class wildcards {
    public static void MyListDisplay(List<?> l){
        System.out.println(l);
    }
    public static void main(String[] args) {
        MyListDisplay(List.of(1,2,3,4,5,6,7,8,9,10));
        MyListDisplay(List.of("Deepa","Deeku"));
    }
}
