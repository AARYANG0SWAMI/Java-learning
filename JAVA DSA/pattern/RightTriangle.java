import java.util.Scanner;
class RightTriangle{
static void pattern(int n){
	for(int i=0;i<n;i++){
		for(int j=0;j<=i;j++){
		System.out.print("* ");
		}
	System.out.println();
	}
}
public static void main(String[] args){
	Scanner sc = new Scanner(System.in);
	System.out.print("Enter the value of n : ");
	int n = sc.nextInt();
	pattern(n);
	sc.close();
}
}
