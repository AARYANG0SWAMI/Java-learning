import java.util.Scanner;
class SumOfDigit{
	public static void main(String[] args){
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter the value of N : ");
	int N = sc.nextInt();
	int m,num,count = 0;
	m = N;

	while(m>0){
	num =  m%10;
	count = count + num;
	m = m/10;
	}
	System.out.println("Sum of number "+ N + " is : " + count );
	}
}
