import java.util.Scanner;

class SumPrime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter starting number: ");
        int start = sc.nextInt();
        System.out.print("Enter ending number: ");
        int end = sc.nextInt();
        int sum = 0;
        for (int i = start; i <= end; i++) {
            int count = 0;
            if (i > 1) { 
            for (int j = 1; j <= i; j++) {
            if (i % j == 0) {
                        count++;
               }}
                if (count == 2) {  
                    sum = sum + i;}
}
}
}
        System.out.println("Sum of prime numbers between " + start + " and " + end + " is: " + sum);
}
}