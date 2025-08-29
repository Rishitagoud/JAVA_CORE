import java.util.Scanner;
class Switchdays {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
        System.out.print("Enter a day: ");
        String day = sc.nextLine();
        switch(day) {
        case "Monday":
        System.out.println("Cricket");
        break;
        case "Tuesday":
        System.out.println("Football");
        break;
        case "Wednesday":
        System.out.println("Tennis");
        break;
        case "Thursday":
        System.out.println("Basketball");
        break;
        case "Friday":
        System.out.println("Kho-Kho");
        break;
        case "Saturday":
        System.out.println("Exercise");
        break;
        case "Sunday":
        System.out.println("Holiday");
        break;
        default:
        System.out.println("Invalid choice");
}
}
}
