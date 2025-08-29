class SumOfColsinTDArray{
    public static void main(String rgs[]){
        int[][] arr={{1,2,3},{4,5,6},{7,8,9}};
        for(int i=0;i<3;i++){
            int sum=0;
            for(int j=0;j<3;j++){
                sum+=arr[j][i];
            }
        System.out.println("Sum of all elements in a column: "+sum);
        }
    }
}