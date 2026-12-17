package DAY3;

public class Printseventoone {
    public static void main(String[] args) {
        int n=8;
        for(int i=n/2;i>=1;i--){
             for(int k=n/2-1;k>=i;k--){
                System.out.print(" ");
            }
            for(int j=1;j<=i*2-1;j++){
                System.out.print(j);
            }
            System.out.println();
        }
        for(int i=1;i<=n/2;i++){
            for(int k=n/2-1;k>=i;k--){
                System.out.print(" ");
            }
            for(int j=1;j<=i*2-1;j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }
}
