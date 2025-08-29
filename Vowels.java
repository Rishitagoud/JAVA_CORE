import java.util.Scanner;
class Vowels {
public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your word: ");
        String word = sc.nextLine(); 
        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);
            char lcWord = Character.toLowerCase(ch);
            if (lcWord == 'a' || lcWord == 'e' || lcWord == 'i' || lcWord == 'o' || lcWord == 'u') {
            System.out.println(ch + " is a vowel");
            } else if (Character.isLetter(ch)) {
            System.out.println(ch + " is a consonant");
            } else {
            System.out.println(ch + " is not a letter");
            }
        }
    }
}
