import java.util.Scanner;
class printName{
	public void print(int i,int n,String name){
		if(i>n)
			return;
		System.out.println(name);
		print(i+1,n,name);
		}
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the value of n: ");
		int n = sc.nextInt();
		System.out.print("Enter the name: ");
		sc.nextLine();
		String name = sc.nextLine();
		printName obj = new printName();
		obj.print(1,n,name);
		}
	}
