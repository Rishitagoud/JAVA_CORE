import java.util.Scanner;
class SunnyNumbers {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your number: ");
        int n = sc.nextInt();
        int next = n + 1;
        boolean isSunny = false;  
        for (int i = 1; i <= next / 2; i++) {
            if (i * i == next) {
                isSunny = true;
                break;             }
        }
        if (isSunny) {
            System.out.println(n + " is a Sunny Number");
        } else {
            System.out.println(n + " is NOT a Sunny Number");
}
}
}	