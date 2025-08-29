import java.util.Scanner;
class InvRATriangle{
public static void main(String args[]){
Scanner sc = new Scanner(System.in);
System.out.println("Enter num of rows: ");
int rows=sc.nextInt();
for(int i=rows;i>=1;i--){
for(int j=rows;j>i;j--){
System.out.print("");
}
for(int k=i;k>=1;k--){
System.out.print("* ");
}
System.out.println();
}
}
}