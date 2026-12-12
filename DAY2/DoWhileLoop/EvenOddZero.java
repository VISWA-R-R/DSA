package DAY2.DoWhileLoop;

public class EvenOddZero {
    public static void main(String[] args) {
        int num=2360556;
        int countEven=0;
        int countodd=0;
        int countzero=0;
        
        do { 
            int digit=num/10;
            if(digit == 0){
                countzero++;
            }
            else if(digit%2==0){
                countEven++;
            }
            else{
                countodd++;
            }
            num=num/10;
        } while (num>0);
        System.out.println("Number of odd number = "+countodd);
        System.out.println("Number of even number = "+countEven);
        System.out.println("Number of zero number = "+countzero);
    }
}
