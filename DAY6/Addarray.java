package DAY6;

public class Addarray {
    public static void main(String[] args) {
        int input[]={1,7,3,4,4,3,2};
        System.out.println(solve(input));
    }
    public static int solve(int[] a){
        int add=0;
        for(int i=0;i<a.length;i++){
            add=add+a[i];
        }
        return add;
    }
}
