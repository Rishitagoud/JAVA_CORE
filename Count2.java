import java.util.Scanner;
class Count2{
public static void main(String args[]){
Scanner sc = new Scanner(System.in);
System.out.println("Enter your range: ");
int  n=sc.nextInt();
int count=1;
for(int i=1;i<=n;i++){
System.out.print(i);
}
System.out.print(count);
count++;
}
}
