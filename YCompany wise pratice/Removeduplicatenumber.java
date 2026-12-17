

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class Removeduplicatenumber {
    public static void main(String[] args) {
        int arr[] = {3, 1, 3, 2, 1};
        List<Integer> li=new ArrayList<>();
        for(int num:arr){
            li.add(num);
        }
        Set<Integer> set1=new LinkedHashSet<>(li);
        System.out.println(set1);
        // System.out.println(Arrays.toString(logic1(arr)));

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
