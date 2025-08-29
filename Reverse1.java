import java.util.Scanner;
class Reverse1 {
public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your string: ");
        String input = sc.nextLine(); 
        int i = input.length()-1;
	System.out.print("Reversed string: ");
	while(i>=0){
	System.out.print(input.charAt(i));
	i--;
}
}
}