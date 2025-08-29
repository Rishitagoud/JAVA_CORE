import java.util.Scanner;

public class SmithNumberSimple {
 
    static int digitSum(int n) {
        int sum = 0;
        while (n > 0) {
            sum = sum + (n % 10);
            n = n / 10;
        }
        return sum;
    }

    static boolean isSmith(int num) {
        int originalSum = digitSum(num);  
        int factorSum = 0;
        int temp = num;
        for (int i = 2; i <= temp / 2; i++) {
            while (num % i == 0) {
                factorSum += digitSum(i);
                num = num / i;
            }
        }

        if (factorSum == 0) return false;

        return (originalSum == factorSum);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        if (isSmith(n)) {
            System.out.println(n + " is a Smith Number");
        } else {
            System.out.println(n + " is NOT a Smith Number");
        }

        sc.close();
    }
}
