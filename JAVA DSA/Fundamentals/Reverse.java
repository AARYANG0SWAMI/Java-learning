import java.util.Scanner;
class Reverse{
	static void reverse(int n){
		int m,id,j,rev =0 ;
		m =n;
		while(m>0){
		id = m % 10;
		rev = rev * 10;
		rev = rev + id;
		m = m/10;
		}
		System.out.println("Revese is : " + rev);
	}
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the value of n: " );
		int n = sc.nextInt();
		reverse(n);
		}
}
