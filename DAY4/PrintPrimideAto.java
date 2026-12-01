package DAY4;

public class PrintPrimideAto {
    public static void main(String[] args) {
        int n=4;
        for(int i=1;i<=n;i++){
            char a='A';
            for(int k=n-i;k>=1;k--){
                System.out.print(" ");
            }
            for(int j=1;j<=i*2-1;j++){
                int index=(i*2-1)/2;
                if(j>index){
                    System.out.print(a);
                    a--;
                } 
                else{
                    System.out.print(a);
                    a++;
                } 
            }
            System.out.println();
        }
    }
}
