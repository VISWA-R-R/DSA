class SecoundLargest {
    public static void main(String[] args) {
        int[] num = {9,4,9,6,5,7,6,5,};
        int n=num.length;
        int largenum=Integer.MIN_VALUE;
        int secoundlarg=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            if(largenum<num[i]){
                secoundlarg=largenum;
                largenum=num[i];
            }
            else if(secoundlarg<num[i] && num[i]!=largenum){
                secoundlarg=num[i];
            }
        }
        System.out.println(secoundlarg);
    }
}
