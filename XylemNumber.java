import java.util.Scanner;

class XylemNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
	System.out.println("Enter you number: ");
        int num = sc.nextInt();
	int Last= num%10;
	num=num/10;
	int sum=0;
	while(num>9){
	int mid=num%10;
	sum=mid+sum;
	num=num/10;
	}
	if(Last+num==sum){
	System.out.println("Xylem number");
	}else{
	System.out.println("Not a Xylem number");
}
}
}
