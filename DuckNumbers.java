import java.util.Scanner;
class DuckNumbers {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your number: ");
        int n = sc.nextInt();
        int temp = n;  
        boolean Duck = false;
        while (temp > 0) {
            if (temp % 10 == 0) {
                Duck = true;  
                break;
            }
            temp /= 10;
        }
        int firstDigit = n;
        while (firstDigit >= 10) {
            firstDigit /= 10;
        }
        if (Duck && firstDigit != 0) {
            System.out.println(n + " is a Duck Number");
        } else {
            System.out.println(n + " is NOT a Duck Number");
   }
}
}