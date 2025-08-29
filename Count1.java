import java.util.Scanner;
class Count1 {
public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your string: ");
        int input = sc.nextInt(); 
	String n=String.valueOf(input);
	System.out.println("The count of the given input is:"+n.length());
}
}