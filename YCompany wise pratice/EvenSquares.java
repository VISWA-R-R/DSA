
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;


class EvenSquares {
    public static void main(String[] args) {
        int[] num= {1, 2, 3, 4, 5, 6};
        List<Integer> listnum=new ArrayList<>();
        for(int num1:num){
            listnum.add(num1);
        }
        // System.out.println(listnum);
        List<Integer> result=listnum.stream()
                            .map(value-> value*value)
                            .filter(value-> value%2==0)
                            .collect(Collectors.toList());

        System.out.println(result);
    }    
}
