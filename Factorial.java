import java.util.Scanner;
class Factorial{
public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your n: ");
        int n = sc.nextInt();
	int sum=1;
	for(int i=1;i<=n;i++){
	sum*=i;
	System.out.println(sum);
}
}
}