import java.util.Scanner;
class PrintEven{
	static void printEven(int n){
		int i;
		for( i = 0; i<=n;i++){
		if(i%2 == 0){
		System.out.println(i+" ");
		}
		}

	}
	public static void main(String [] args ){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the value of n : ");
		int n = sc.nextInt();
		printEven(n);
	}
}
