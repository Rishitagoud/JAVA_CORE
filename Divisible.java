
import java.util.Scanner;
class Divisible{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your number: ");
        int number = sc.nextInt();
	if(number%5==0 & number%3==0){
	   System.out.println("The number is divisible by both 3 and 5");
	} else if (number%5==0){
	   System.out.println("The number is divisible by only 5");
	} else if (number%3==0){
	   System.out.println("The number is divisible by only 3");
	} else {
	   System.out.println("The number is not divisible by both 3 and 5");
	}
	sc.close();
    }
}
        
