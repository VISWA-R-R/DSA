package DAY6;

import java.util.Arrays;

public class Arrayrevers {
    public static void main(String[] args) {
        int a[]={4,3,2,1,6};
        int n=a.length;
        int rev[]=new int[n];
        int j=0;
        for(int i=n-1;i>=0;i--){
            rev[j]=a[i];
            j++;
        }
        System.out.println(Arrays.toString(rev));
    }
}
