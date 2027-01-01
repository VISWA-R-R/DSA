package DAY14;

import java.util.Arrays;

public class Findthekeyremovenext {
    public static void main(String[] args) {
        int arr[]={3,6,8,12,17,16,18,26,35,38};
        int key=35;
        int n=arr.length;
        int i=0;
        int j=n-1;
        int count=0;
        while(i<j){
            if(arr[i]!=key && arr[j]!=key ){
                i++;
                j--;
                count++;
            }
            else if(arr[i]==key && arr[j]!=key){
                count++;
                System.out.println(i);
                break;
            }
            else if(arr[i]!=key && arr[j]==key){
                count++;
                // System.out.println(j);
                i++;
                break;
            }
        }
        // System.out.println(i);
        // System.out.println(count);
        int arr2[]=new int[n-1];
        int z=0;
        for(int k=0;k<n;k++){
            if(k==count) continue;
            else{
                arr2[z]=arr[k];
                z++;
            }
        }
        System.out.println(Arrays.toString(arr2));
    }
}
