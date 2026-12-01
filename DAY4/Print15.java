package DAY4;

public class Print15 {
    public static void main(String[] args) {
        int n=4;
        for(int i=n;i>=1;i--){
            for(int k=n-i;k>=1;k--){
                System.out.print(" ");
            }
            for(int j=1;j<=i*2-1;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
