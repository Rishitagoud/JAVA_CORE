import java.util.Scanner;
class Count {
public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your string: ");
        String input = sc.nextLine(); 
        int Count = input.length();
	System.out.println("The count of the given input is:"+Count);
}
}