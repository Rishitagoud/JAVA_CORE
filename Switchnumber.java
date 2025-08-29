import java.util.Scanner;
class Switchnumber {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter number a: ");
        int a = sc.nextInt();
	System.out.println("Enter number b: ");
	int b = sc.nextInt();
	System.out.println("Enter number c: ");
	int c = sc.nextInt();
	System.out.println("Enter operator: ");
	String op = sc.next();
        switch(op) {
        case "+":
        System.out.println(a+b+c);
        break;
        case "-":
        System.out.println(a-b-c);
        break;
        case "*":
        System.out.println(a*b*c);
        break;
        default:
        System.out.println("Invalid choice");
}
}
}
