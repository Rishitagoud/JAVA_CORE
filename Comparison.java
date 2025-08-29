import java.util.Scanner;

class Comparison {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your n1: ");
        int n1 = sc.nextInt();
        System.out.print("Enter your n2: ");
        int n2 = sc.nextInt();
        System.out.print("Enter your n3: ");
        int n3 = sc.nextInt();
	System.out.print("Enter your n4: ");
        int n4 = sc.nextInt();
        if (n1 > n2 && n1 > n3 && n1 > n4) {
            System.out.println("n1 is greater than n2 , n3 and n4");
        } else if (n2 > n1 && n2 > n3) {
            System.out.println("n2 is greater than n1 , n3 and n4");
        } else if (n3 > n1 && n3 > n2) {
            System.out.println("n3 is greater than n1 , n2 and n4");
	} else if (n3 > n1 && n3 > n2) {
            System.out.println("n4 is greater than n1 , n2 and n3");
        } else {
            System.out.println("there are similar numbers");
        }
	sc.close();
    }
}
