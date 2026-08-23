import java.util.Scanner;
class Rhombus{
	static void rhombus(int n){
		int i,j,k;
		for(i = 1;i<=n;i++){
			for(j = 1; j<=n-i;j++)
			System.out.print("  ");
			for(k = 1;k<=n;k++)
			System.out.print("*  ");
		System.out.println();
		}
		}
	public static void main(String[] args ){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the value of n : ");
		int  n = sc.nextInt();
		rhombus(n);
		sc.close();
		}
}
