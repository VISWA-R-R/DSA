package DAY1;

public class AtoZdoWhile {
    public static void main(String[] args) {
        char a='A';
        int i=1;
        do { 
            System.out.println(a);
            a=(char)(a+i);
        } while (a<='Z');
        i++;
    }
}
