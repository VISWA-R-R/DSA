
import java.util.Arrays;

class Largefirstandsmall{
    public static void main(String[] args) {
        int arr[]={2,-3,8,-8,6,-2,4,-1,5,7,8,2,1,6};
        int n=arr.length;
        int newarr[]=new int[n];
        int pos1=0;
        int neg1=0;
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
        int p=0;
        int ne=0;
        for(int i=0;i<n;i++){
            if(arr[i]>0){
                pos[p]=arr[i];
                p++;
            }
            else{
                neg[ne]=arr[i];
                ne++;
            }
        }
        int j=0;
        int pos2=pos.length;
        int h=0;
        for (int i = 0; i < newarr.length; i++) {
            if(j < pos2 && pos[j]>0){
                newarr[i]=pos[j];
                j++;
            }
            else{
                newarr[i]=neg[h];
                h++;
            }
            
        }
        System.out.println(Arrays.toString(newarr));
        // System.out.println(Arrays.toString(pos));
        // System.out.println(Arrays.toString(neg));
    }
}