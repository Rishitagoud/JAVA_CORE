import java.util.Scanner;
class AlphaNumericPyramid{
public static void main(String args[]){
Scanner sc = new Scanner(System.in);
System.out.println("Enter number of rows: ");
int n=sc.nextInt();
char ch='a';
for(int i=1;i<=n;i++){
for(int j=1;j<=n;j++){
if(j<=i){
if((i+j)%2!=0){
System.out.print(j);
}
else{
System.out.print((char)(ch+(j-1)));
}
}
}
System.out.println();
}
}
}