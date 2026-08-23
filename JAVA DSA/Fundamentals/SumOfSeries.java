import java.util.Scanner;
class SumOfSeries{
	static void sumOfSeries(int n){
		int i,count=0;
	for(i=1;i<=n;i++){
		if(i%2 == 0)
		count = count - i;
		else
		count = count + i;
	}
	System.out.println("Sum of series is : " + count);
	
	}
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the value of n : ");
		int n = sc.nextInt();
		sumOfSeries(n);
	}
}
