import java.util.Scanner;
class RecursionReverse {
    public static int RN(int n, int rev) {
        if (n == 0) {
            return rev;
        }
        rev = rev * 10 + (n % 10);
        return RN(n / 10, rev);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        int reversed = RN(num, 0); 
        System.out.println("Reversed number: " + reversed);
    }
}
