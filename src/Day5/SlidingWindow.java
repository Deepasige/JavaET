package Day5;

public class SlidingWindow {
    static void main(String[] args) {
        int[] arr={2,9,31,-4,21,7};
        int k=3;
        int wSum=0;
        int mSum=0;
        for(int i=0;i<k;i++){
            wSum+=arr[i];
        }
        mSum=wSum;
        for(int i=k;i< arr.length;i++){
            wSum=wSum-arr[i-k]+arr[i];
            mSum=Math.max(wSum,mSum);
        }
        System.out.println(mSum);
    }
}
