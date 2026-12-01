package DAY4;

public class Print16 {
    public static void main(String[] args) {
        int n=4;
        int num=0;
        
        for(int i=1;i<=n;i++){
           
            int index=num+n;
            for(int j=1;j<=n;j++){
                if(i%2==0){
                    for(int k=index;k>=4;k--){
                        System.out.print(k+" ");
                    }
                    num++;
                }
                else{
                    num++;
                    System.out.print(num+" ");
                }
                // System.out.print(index);
            }
            System.out.println();
            // System.out.println(num);
            
        }
    }
}
