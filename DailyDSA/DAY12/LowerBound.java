package DAY12;

public class LowerBound {
    public static void main(String[] args) {
        int arr[]={7,9,10,12,15,16,17,18,18,20};
        int x=8;
        System.out.println(binarysearch(arr, x));

    }
    public static int binarysearch(int a[],int ele){
        int i=0,j=a.length;
        while(i<=j){
            int mid=(i+j)/2;
            if(a[mid]==ele){
                return mid;
            }
            else if(ele<a[mid]){
                j=mid-1;
            }
            else{
                i=mid+1;
            }
        }
        return 1;
    }
}
