import java.util.Scanner;
class GreatestCommonDivisor {
    public int GCD(int m, int n) {
        if (n == 0) {
            return m;
        }
        return GCD(n, m % n);
    }
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int m = sc.nextInt();
        System.out.print("Enter second number: ");
        int n = sc.nextInt();
        int result = GCD(m, n);  
        System.out.println("GCD is: " + result);
    }
}
