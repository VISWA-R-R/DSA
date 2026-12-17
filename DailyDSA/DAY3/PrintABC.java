package DAY3;

public class PrintABC {
    public static void main(String[] args) {
        int rows=4;
        for(int i=rows;i>=1;i--){
            char a='A';
            for(int j=0;j<=rows-i;j++){
                System.out.print(" ");
            }
            for(int k=0;k<i;k++){
                char num2=(char)(a+k);
                System.out.print(num2);
            }
            for(int k=i-2;k>=0;k--){
                char num=(char)(a+k);
                System.out.print(num);
            }
            System.out.println();
        }
        for(int i=2;i<=rows;i++){
             char a='A';
            for(int j=0;j<=rows-i;j++){
                System.out.print(" ");
            }
            for(int k=0;k<i;k++){
                char num2=(char)(a+k);
                System.out.print(num2);
            }
            for(int k=i-2;k>=0;k--){
                char num=(char)(a+k);
                System.out.print(num);
            }
            System.out.println();
        }
    }
}
