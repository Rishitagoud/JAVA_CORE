import java.util.Scanner;
class RecursionDigitSum{
public static int DS(int n){
if (n==0){
return 0;
}
return ((n%10) + DS(n/10));
}
public static int FR(int n){
if(n<=9){
return n;
}
int sum=DS(n);
return FR(sum);
}
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
System.out.println("Enter your number: ");
int n=sc.nextInt();
int result=DS(n);
System.out.println(result);
if(result>9){
int finalresult=FR(result);
System.out.println(finalresult);
}
}
}