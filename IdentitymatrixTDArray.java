class IdentitymatrixTDArray{
    public static void main(String args[]){
        int arr[][]={{1,0,0},{0,1,0},{0,0,1}};
        boolean flag=false;
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length;j++){
                if(i==j){
                    if(arr[i][j]==1){
                        flag=true;
                        break;
                    }
                }
            }
        }     
                
        if(flag){
            System.out.println("It is an identity matrix");
        }
        else{
            System.out.println("It is not an identity matrix");
        
        }
    }
}