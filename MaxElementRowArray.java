class MaxElementRowArray {
    public static void main(String[] args) {
        int[][] arr = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };
        for (int i = 0; i < 3; i++) {
            int max = 0;
            for (int j = 0; j < 3; j++) {
                if (arr[i][j]>max){
                    max=arr[i][j];
                }
            }
            System.out.println("Max of all elements in a row: " + max);
        }
    }
}