import java.util.Scanner;
class BuzzNumbers{
public static void main(String args[]){
Scanner sc = new Scanner(System.in);
System.out.println("Enter your number: ");
int n=sc.nextInt();
if(n%7==0 || n%10==7){
System.out.println("It is a Buzz number");
}else{
System.out.println("It is not a buzz number");
}
}
}