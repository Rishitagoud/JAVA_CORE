import java.util.Scanner;

class Triangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your a1: ");
        int a1 = sc.nextInt();
        System.out.print("Enter your a2: ");
        int a2 = sc.nextInt();
        System.out.print("Enter your a3: ");
        int a3 = sc.nextInt();
	if (a1==a2 && a2==a3){
	System.out.println("EQUILATERAL TRIANGLE");
	} else if (a1==a2 || a2==a3 || a3==a1){
	System.out.println("ISOSCELES TRIANGLE");
	}else {
	System.out.println("SCALAR TRIANGLE");
}
}
}
