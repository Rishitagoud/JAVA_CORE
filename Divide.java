import java.util.Scanner;
class Divide{
public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your n1: ");
        int n1 = sc.nextInt();
	System.out.print("Enter your n2: ");
	int n2 = sc.nextInt();
	if(n1%n2==0){
	System.out.println("n1 and n2 are Divisible by eachother");
	}else{
	System.out.println("n1 and n2 are not Divisible by eachother");
}
}
}