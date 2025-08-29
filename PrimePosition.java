import java.util.Scanner;

class NthPrime {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the position of prime number: ");
        int pos = sc.nextInt();

        int countPrimes = 0; // how many primes found so far
        int num = 2;         // starting number to check
        int nthPrime = -1;   // store result

        while (countPrimes < pos) {
            int count = 0;

            // check if num is prime
            for (int i = 1; i <= num; i++) {
                if (num % i == 0) {
                    count++;
                }
            }

            if (count == 2) { // prime
                countPrimes++;
                nthPrime = num;
            }

            num++;
        }

        System.out.println("Prime at position " + pos + " is: " + nthPrime);
    }
}
