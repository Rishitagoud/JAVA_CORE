class SymmetricmatrixArray{
    public static void main(String args[]){
        int[][] arr={{5,4,3},{4,7,2},{3,2,1}};
        boolean flag=false;
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length;j++){
                if(arr[i][j]==arr[j][i]){
                    flag=true;
                }
            }
        }
        if(flag){
            System.out.println("It is a Symmetric matrix");
        }else{
            System.out.println("It is not a symmetric matrix");
    
        }
    }
}