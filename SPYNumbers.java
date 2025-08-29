import java.util.Scanner;
class SPYNumbers{
public static void main(String args[]){
Scanner sc =new Scanner(System.in);
System.out.println("Enter your number: ");
int n=sc.nextInt();
int sum=0;
int prod=1;
while(n>0){
sum=sum+(n%10);
prod=prod*(n%10);
n=n/10;
}
if(sum==prod){
System.out.println("It is a spy number");
}else{
System.out.println("It is not a spy number");
}
}
}
