import java.util.Scanner;
class BasePower1 {
public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your Base Number: ");
        int m = sc.nextInt(); 
	System.out.print("Enter your Power Number: ");
        int n = sc.nextInt();
	int sum=1;
	int i=0;
	while(i!=n){
	sum*=m;
i++;
}
	System.out.println(m+" to the power "+n+" value is "+ sum);
}
} 
