import java.util.Scanner;
class ThreeDigitNum{
	public static void main(String[] args){
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter the number : ");
	int num = sc.nextInt();
	if (num>=100 && num<=999)
	System.out.println("Entered number is three digit number : ");
	else
	System.out.println("Entered number is not the three digit number : ");
	}
}
