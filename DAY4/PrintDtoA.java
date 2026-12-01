package DAY4;

public class PrintDtoA {
    public static void main(String[] args) {
        int n=4;
        for(int i=1;i<=n;i++){
            char d='D';
            for(int j=1;j<=i;j++){
                System.out.print(d);
                d--;
            }
            System.out.println();
        }
    }
}
