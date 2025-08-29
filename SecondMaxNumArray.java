class SecondMaxNumArray{
    public static void main(String args[]){
        int[] arr={1,6,4,5,9,8};
        int max=arr[0];
        int secondmax=arr[0];
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                secondmax=max;
                max=arr[i];
            }
            else if(arr[i]>secondmax && arr[i]!=max){
                secondmax=arr[i];
            }
        }
        System.out.println("Second maximum number is: "+secondmax);
    }
}
    