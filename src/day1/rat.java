
import java.util.*;
public class rat {
    public static void main(String[] args){
        int[] arr={2,8,3,5,7,4,1,2};
        int r=7,unit=2,n=8;
        int totalFood=r*unit;
        int sum=0;
        if(n==0){
            System.out.println(-1);
        }
        for(int i=0;i<n;i++){
            sum+=arr[i];
            if(sum>totalFood){
                System.out.println(i+1);
                break;
            }
            if(sum<totalFood){
                System.out.println(0);
            }

        }

    }
}