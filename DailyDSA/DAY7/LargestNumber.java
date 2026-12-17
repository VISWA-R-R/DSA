package DAY7;

import java.util.Arrays;

public class LargestNumber {
    public static void main(String[] args) {
        int arr[]={2,3,5,7,7,2,1,7,8,9};
        System.out.println("first logic = "+logic1(arr));
        System.out.println("secound logic = "+logic2(arr));
    }
    public static int logic1(int a[]){
        Arrays.sort(a);
        return a[a.length - 1];
    }
    public static int logic2(int a[]){
        int large=a[0];
        int n=a.length;
        for(int i=1;i<n;i++){
            if(a[i]>large){
                large=a[i];
            }
        }
        return large;
    }
}
