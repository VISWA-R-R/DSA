import java.util.Arrays;

class ZigZag {
    public static void main(String[] args) {
        int matrix[][]={{1,2,3},
                        {4,5,6},
                        {7,8,9}
                        };
        int n=matrix.length;
        int zigzag[][]=new int[n][];
        for(int i=0;i<n;i++){
            zigzag[i]=new int[matrix[i].length];
            for(int j=0;j<matrix[i].length;j++){
                if(i%2==0){
                    zigzag[i][j]=matrix[i][j];
                }
                else{
                    zigzag[i][j]=matrix[i][matrix[i].length-1-j];
                }
            }
        }
        for(int[] row:zigzag){
            System.out.println(Arrays.toString(row));
        }
    }
}
