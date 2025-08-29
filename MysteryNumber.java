import java.util.Scanner;
public class MysteryNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int mystery = 42; 
        System.out.println("Guess the Mystery Number: ");
        int guess = sc.nextInt();
        if (guess == mystery) {
            System.out.println("Congratulations! You guessed the Mystery Number.");
        } else if (guess < mystery) {
            System.out.println("Too low! Try a higher number.");
        } else {
            System.out.println("Too high! Try a lower number.");
}
}}