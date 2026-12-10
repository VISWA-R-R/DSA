package DAY5;

public class GCD {
    public static int GCD1(int a,int b){
        int gcd=0;
        for(int i=1;i<=Math.min(a,b);i++){
            if(a%i==0 && b%i==0){
                gcd=i;
            }
        }
        return gcd;
    }
    public static void main(String[] args) {
        int a=18;
        int b=12;
        
        System.out.println(GCD1(a, b));
    }
}
