package day1;
import java.util.*;
public class Max{
    public static void main(String[] args){
        int arr[]={1,4,6,2,9,4};
        int max=Integer.MIN_VALUE;
        for(int i=0;i<arr.length-1;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        System.out.println(max);
    }
}
