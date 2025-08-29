import java.util.Scanner;
class Diamond{
public static void main(String args[]){
Scanner sc = new Scanner(System.in);
System.out.println("Enter number of rows: ");
int n=sc.nextInt();
for(int i=0;i<n*2-1;i++){
for(int j=0;j<n*2-1;j++){
if((i+j ==n-1 || j-i ==n-1) || i-j ==n-1 || i+j ==3*(n-1)){
System.out.print("* ");
}else{
System.out.print(" ");
}
}
System.out.println();
}
}}
 

