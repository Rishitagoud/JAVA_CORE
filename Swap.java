class Swap{
public static void main(String args[]){
int[] arr = {1, 0, 2, 0, 3};
int k=0;
for(int i=0;i<arr.length;i++){
if(arr[i]!=0){
arr[k]=arr[i];
k++;
}}
 while (k < arr.length) {
            arr[k] = 0;
            k++;
        }
for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
}
}
}
