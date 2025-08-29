class SumOfBothDiagArray {
    public static void main(String[] args) {
        int[][] arr = { { 1, 2, 3 }, { 4, 6, 7 }, {10, 11, 12} };
        int sum = 0;
        for (int i = 0; i < 3; i++) {
            for(int j=0;j<3;j++){
                if(i==j || i+j==2){
                    sum+=arr[i][j];
                }
            }
        }
        System.out.println("Sum of all elements in both diagonal: " + sum);
    }
}

            