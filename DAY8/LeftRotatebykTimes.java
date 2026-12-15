package DAY8;

import java.util.Arrays;

public class LeftRotatebykTimes {
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,6,7,8};
        int k=3;
        System.out.println(Arrays.toString(logic(arr, k)));
    }
    public static int[] logic(int arr[],int k){
        int n=arr.length;
        for(int i=0;i<k;i++){
            int temp=arr[0];
            for(int j=1;j<n;j++){
                arr[j-1]=arr[j];
            }
            arr[n-1]=temp;
        }
        return arr;
    }
}
