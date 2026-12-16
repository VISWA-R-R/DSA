

import java.util.ArrayList;
import java.util.Arrays;

public class Removeduplicatenumber {
    public static void main(String[] args) {
        int arr[] = {3, 1, 3, 2, 1};
        System.out.println(Arrays.toString(logic1(arr)));

    }

    public static int[] logic1(int arr[]) {
        ArrayList<Integer> al = new ArrayList<>();
        for (int number : arr) {
            if (!al.contains(number)) {
                al.add(number);
            }
        }
        int[] result = new int[al.size()];
        for (int i = 0; i < al.size(); i++) {
            result[i] = al.get(i);
        }
        return result;
    }
}
