package DAY11;

import java.util.Arrays;

public class Rearrangetheelement {
    public static void main(String[] args) {
        int arr[]={2,-3,8,-8,6,-2,4,-1};
        int n=arr.length;
        int pos1=0;
        int neg1=0;
        int abc[]=new int[n];
        for(int i=0;i<n;i++){
            if(arr[i]>0){
                pos1++;
            }
            else{
                neg1++;
            }
        }
        int pos[]=new int[pos1];
        int neg[]=new int[neg1];
        int m=0;
        int x=0;
        for(int i=0;i<n;i++){
            if(arr[i]>0){
                pos[m]=arr[i];
                m++;
            }
            else{
                neg[x]=arr[i];
                x++;
            }
        }
        int z=0;
        int f=0;
        for(int i=0;i<n;i++){
            if(i%2==0){
                abc[i]=pos[z];
                z++;
            }
            else{
                abc[i]=neg[f];
                f++;
            }
        }
        // System.out.println(pos.length);
        // System.out.println(neg.length);
        // System.out.println(Arrays.toString(arr));
        // System.out.println(Arrays.toString(neg));
        // System.out.println(Arrays.toString(pos));
        System.out.println(Arrays.toString(abc));
        
        
    }
}
