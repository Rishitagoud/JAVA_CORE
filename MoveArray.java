class MoveArray {
    public static void main(String args[]) {
        int arr[] = {10, 20, 30, 40};
        for (int i = arr.length - 1; i > 0; i--) {
            arr[i] = arr[i - 1];
        }
        arr[0] = 0; 
        System.out.println("Array after moving elements to the right:");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}