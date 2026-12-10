package DAY5;

public class GCD2 {
    public static void main(String[] args) {
        int a=54;
        int b=10;

        System.out.println("the answer from gcd 1 = "+logic1(a,b));
        System.out.println("the answer from gcd 2 = "+logic2(a,b));

    }
    public static int logic1(int a,int b){
        while(a!=0 && b!=0){
            if(a>b){
                a=a%b;
            }
            else{
                b=b%a;
            }
        }
        if(a==0) return b;
        else return a;
    }
    
    public static int logic2(int a,int b){
        while(a!=0 && b!=0){
            if(a>b){
                a=a%b;
            }
            else{
                b=b%a;
            }
        }
        if(a==0) return b;
        else return a;

    }
}
