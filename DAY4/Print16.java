package DAY4;

public class Print16 {
    public static void main(String[] args) {
        int n=4;
        int num=1;
        for(int i=1;i<=n;i++){
           if(i%2==1){
            for(int j=1;j<=n;j++){
                System.out.print(num+" ");
                num++;
            }
           }
           else{
            int value=num+n-1;
            for(int j=1;j<=n;j++){
                System.out.print(value+" ");
                value--;
                num++;
            }
           }
            
            System.out.println();
            
        }
    }
}
