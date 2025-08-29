import java.util.Scanner;

class Grading {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your marks: ");
        int marks = sc.nextInt();
	if(marks > 0 && marks <=33){
            System.out.println("Your Grade is D");
        } else if (marks > 33 && marks <= 50) {
            System.out.println("Your Grade is C");
        } else if (marks > 50 && marks <= 70) {
            System.out.println("Your Grade is B");
        } else if (marks > 70 && marks <= 90) {
            System.out.println("Your Grade is A");
        } else if (marks > 90 && marks <= 100) {
            System.out.println("Your Grade is A+");
        } else {
            System.out.println("Invalid input");
        }

        sc.close();
    }
}
