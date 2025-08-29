import java.util.Scanner;
class PronicNumbers {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your number: ");
        int n = sc.nextInt();
        boolean isPronic = false; 
        for (int i = 1; i <= n / 2; i++) {
            if (n == i * (i + 1)) {
                isPronic = true;
                break; 
            }
        }
        if (isPronic) {
            System.out.println("It is a Pronic number");
        } else {
            System.out.println("It is not a Pronic number");
        }
}
}