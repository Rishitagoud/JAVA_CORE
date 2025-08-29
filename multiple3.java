import java.util.Scanner;
class multiple3{
public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your n: ");
        int n = sc.nextInt();
	int sum=0;
	for(int i=n;i>=1;i--){
	if(i%3==0){
	sum+=i;
System.out.println(i);
}
}
	System.out.println("The sum of odd numbers in given range is: "+sum);


if(sum%2==0){
System.out.println("The sum is even");
}else{
System.out.println("The sum is odd");
}
}
}
