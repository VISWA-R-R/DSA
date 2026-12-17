package DAY7;

public class SingleNumber {
    public static void main(String[] args) {
        int[] a = {2,5,5,1,2,};
        System.out.println(logic1(a));
    }

    public static int logic1(int[] a) {
        int n = a.length;
        for (int i = 0; i < n; i++) {
            int count = 0;
            for (int j = 0; j < n; j++) {
                if (a[j] == a[i]) {
                    count++;
                }
            }
            if (count == 1) {
                return a[i];
            }
        }
        return -1;
    }
    
}
