import java.util.Scanner;
class SumOfNumbers{
	public static void main(String[] args){
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter the number of digits: ");
	int s = sc.nextInt();
	System.out.println("Enter the digits : ");
	int num,count = 0;
	for(int i=0 ;i<s;i++){
	num = sc.nextInt();
	count = count+ num;
	}
	System.out.println("Sum of digits is : " +  count);
	sc.close();
	}
}

