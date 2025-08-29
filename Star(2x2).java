import java.util.Scanner;
class Star(2x2){
public static void main(String args[]){
Scanner sc = new Scanner(System.in);
System.out.println("Enter number of stars: ");
int n=sc.nextInt();
for(int i=0;i<=n;i++){
for(int j=0;j<=n;j++){
System.out.print("*");
}
System.out.println();
}
}
}