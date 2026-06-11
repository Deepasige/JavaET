package questions.TCS;

public class MoveZeros {
    public static void main(String[] args) {
        int arr[]={4,5,0,1,9,0,5,0};
        int j=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]!=0) {
                arr[j]=arr[i];

                j++;
            }
        }
        for(int i=j;i< arr.length;i++){
            arr[i]=0;
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
    }
}
