import java.util.Scanner;
class Diagonal{
public static void main(String args[]){
Scanner sc = new Scanner(System.in);
System.out.println("Enter number of stars: ");
int n=sc.nextInt();
for(int rows=0;rows<n;rows++){
for(int cols=0;cols<n;cols++){
if(rows==cols || cols==n-rows-1){
System.out.print("* ");
}else{
System.out.print("  ");
}
}
System.out.println();
}
}
}
