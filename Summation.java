import java.util.Scanner;
class Summation{
public static void main(String args[]){
Scanner sc = new Scanner(System.in);
System.out.println("Enter the number: ");
int num=sc.nextInt();
int Last=num%10;
num=num/10;
int sum=Last;
while(num>0){
int rem=num%10;
sum=rem+sum;
num=num/10;
}
int result=sum+num;
System.out.println(result);
if(result>9){
int LD=result%10;
result=result/10;
int FResult=LD+result;
System.out.println(FResult);
}
}
}