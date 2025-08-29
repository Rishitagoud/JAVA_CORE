import java.util.Scanner;
public class StrongNumber {
    static int factorial(int n) {
        int fact = 1;
        for (int i = 1; i <= n; i++) {
            fact = fact * i;
        }
        return fact;
    }
    static boolean isStrong(int num) {
        int sum = 0, temp = num;
                while (temp > 0) {
            int digit = temp % 10;
            sum = sum + factorial(digit); 
            temp = temp / 10;
        }
        return sum == num;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        
        if (isStrong(n)) {
            System.out.println(n + " is a Strong Number");
        } else {
            System.out.println(n + " is NOT a Strong Number");
        }
 }
}