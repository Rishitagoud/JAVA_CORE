import java.util.Scanner;
class SummationRec {
    public static int sumDigits(int num) {
        if (num == 0) {
            return 0;
        }
        return (num % 10) + sumDigits(num / 10);
    }
    public static int reduceToSingle(int num) {
        if (num <= 9) { 
            return num;
        }
        int sum = sumDigits(num);
        return reduceToSingle(sum); 
    }
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number: ");
        int num = sc.nextInt();
        int result = sumDigits(num);
        System.out.println("First Summation: " + result);
        if (result > 9) {
            int finalResult = reduceToSingle(result);
            System.out.println("Reduced Result: " + finalResult);
        }
    }
}
