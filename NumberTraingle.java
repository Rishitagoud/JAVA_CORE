import java.util.Scanner;
class NumberTraingle{
public static void main(String args[]){
Scanner sc = new Scanner(System.in);
System.out.println("Enter number of rows: ");
int n=sc.nextInt();
int sum=1;
for(int i=1;i<=n;i++){
for(int j=1;j<=n;j++){
if(i%2==0){
if(j%2!=0){
System.out.print("0");
}}
else if(i%2!=0){
if(j%2==0){
System.out.print("0");
}}
else{
sum+=1;
System.out.print(sum);
}
}
}
}
}
