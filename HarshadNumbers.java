import java.util.Scanner;
class HarshadNumbers{
public static void main(String args[]){
Scanner sc = new Scanner(System.in);
System.out.println("Enter your number: ");
int n=sc.nextInt();
int org=n;
int sum=0;
while(n>0){
sum=sum+(n%10);
n=n/10;
}
System.out.println(sum);
System.out.println(org%sum);
if(org%sum==0){
System.out.println("It is a harshad number");
}else{
System.out.println("It is not a harshad number");
}
}
}