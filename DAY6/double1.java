package DAY6;

import java.util.Arrays;
import java.util.Scanner;

public class double1 {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter the size of the array = ");
        int n=sc.nextInt();
        double[] size=new double[n];
        for(int i=0;i<size.length;i++){
            System.out.print("Enter the value "+i+" = ");
            size[i]=sc.nextDouble();
        }
        System.out.println(Arrays.toString(size));
    }
}
