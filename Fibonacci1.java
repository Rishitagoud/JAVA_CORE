import java.util.Scanner;

class Fibonacci1 {
public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of terms: ");
        int n = sc.nextInt();
        int a = 0, b = 1;
        for (int i = 1; i < n; i++) {
            int next = a + b;
            a = b;
            b = next;
        }

        System.out.println("Last number in Fibonacci Series: " + a);
}
}