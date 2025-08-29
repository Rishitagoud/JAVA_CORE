import java.util.Scanner;
class Palindrome {
public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
	System.out.print("enter the input:");
	int num=sc.nextInt();
	int original = num;
	int rev=0;
	while(num!=0){
	int rem=num%10;
	rev=rev*10+rem;
	num=num/10;
}
System.out.println(rev);
if(rev==original){
System.out.println("It is a Palindrome");
}else{
System.out.println("It is not a Palindrome");
}
}
}