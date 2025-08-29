class SumOfDiagArray {
    public static void main(String[] args) {
        int[][] arr = { { 1, 2, 3 }, { 4, 6, 7 }, {10, 11, 12} };
        int sum = 0;
        int sum1=0;
        for (int i = 0; i < 3; i++) {
            for(int j=0;j<3;j++){
                if(i==j){
                    sum+=arr[i][j];
                }
                if (i+j==2){
                    sum1+=arr[i][j];
                }
            }
        }
        System.out.println("Sum of all elements in 1st diagonal: " + sum);
        System.out.println("Sum of all elements in 2nd other diagonal: " + sum1);
    }
}

            