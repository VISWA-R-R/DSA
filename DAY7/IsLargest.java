package DAY7;

public class IsLargest {
    public static void main(String[] args) {
        int arr[]={2,3,5,7,1,4,8,6,9};
        System.out.println(logic1(arr));
    }
    public static boolean logic1(int a[]){
        int n=a.length;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(a[i] > a[j]){
                    return true;
                }
            }
        }
        return false;
    }
}
