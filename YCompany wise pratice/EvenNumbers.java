import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

class EvenNumbers {
    public static void main(String[] args) {
        int[] num= {1, 2, 3, 4, 5, 6};
        int n=num.length;
        for(int i=0;i<n;i++){
            if(num[i]%2==0){
                System.out.println(num[i]);
            }
        }

        List<Integer> listnum=new ArrayList<>();
        for(int number : num){
            listnum.add(number);
        }
        // System.out.println(listnum);

        List<Integer> result=listnum.stream()
                        .filter(value -> value % 2 == 0)
                        .collect(Collectors.toList());

        System.out.println(result);
    }
}
