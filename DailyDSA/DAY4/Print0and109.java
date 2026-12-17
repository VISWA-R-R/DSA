package DAY4;

public class Print0and109 {
    public static void main(String[] args) {
        int n=4;
        int num=1;
        for(int i=n;i>=1;i--){
             for(int k=n-i;k>=1;k--){
                System.out.print(" ");
            }
            for(int j=1;j<=i*2-1;j++){
                // System.out.print("*");
                if(num%2==0){
                    System.out.print(0);
                    num++;
                }else{
                    System.out.print(1);
                    num++;
                }
            }
            System.out.println();
        }
        for(int i=1;i<=n;i++){
            for(int k=n-i;k>=1;k--){
                System.out.print(" ");
            }
            for(int j=1;j<=i*2-1;j++){
                // System.out.print("*");
                if(num%2==0){
                    System.out.print(1);
                    num++;
                }else{
                    System.out.print(0);
                    num++;
                }
            }
            System.out.println();
        }
    }
}
