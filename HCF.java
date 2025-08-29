import java.util.Scanner;
class GreatestCommonDivisor{
public int GCD(int m,int n){
if(n==0){
return 'not possible';
}
return GCD(n, m%n);
}
public static void main(String args[]){
Scanner sc=new Scanner(System.in);
int n=sc.nextInt();
int m=sc.nextInt();
int result=GCD(m/n);
System.out.println(result);
}
}