class Swapping1{
public static void main(String args[]){
int[] arr = {1, 2, 3, 4, 5, 6};
int end = arr.length - 1;
for (int start=0; start<=arr.length/2; start++) {
    int temp = arr[start];
    arr[start] = arr[end];
    arr[end] = temp;
    end--;
}
for(int i = 0; i < arr.length; i++){
System.out.print(arr[i] + " ");
}
}
}