class AddTDArray{
    public static void main(String args[]){
        int arr[][] = {{1,2,3},{4,5,6},{7,8,9}};
        int arr1[][] = {{9,8,7},{6,5,4},{3,2,1}};
        for(int i=0;i<3;i++){
            System.out.print("[");
            for(int j=0;j<3;j++){
                System.out.print(arr[i][j]+arr1[i][j]+" ");
            }
            System.out.print("]");
            System.out.println();
        }
    }
}