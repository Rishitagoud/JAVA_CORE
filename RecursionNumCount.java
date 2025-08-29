import java.util.Scanner;

class RecursionNumCount {
    public static int countNum(int no) {
        if (no == 0) {
            return 0;
        } else {
            return 1 + countNum(no / 10);
        }
    }
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        if (num == 0) {
            System.out.println("Count of digits: 1");
        } else {
            int count = countNum(num);
            System.out.println("Count of digits: " + count);
        }
    }
}
