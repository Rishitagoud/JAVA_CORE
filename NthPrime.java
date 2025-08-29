
import java.util.Scanner;
class NthPrime {
public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the position of prime number: ");
        int pos = sc.nextInt();

        int countPrimes = 0;  
        int num = 2;          
        int nthPrime = 0;     

        while (countPrimes < pos) {
            int count = 0;

            for (int i = 1; i <= num; i++) {
                if (num % i == 0) {
                    count++;
                }
            }

            if (count == 2) {   // prime number
                countPrimes++;
                nthPrime = num;
            }

            num++;
        }

        System.out.println("Prime at position " + pos + " is: " + nthPrime);
    }
}
