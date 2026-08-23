import java.util.Scanner;
class Array{
	public static void main(String[] args){
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter the Size of Array");
	int s = sc.nextInt();
	int [] arr = new int[s];
	System.out.println("Enter the elements of  array");
	for(int i=0 ;i<s;i++){
	arr[i] = sc.nextInt();
	}
	System.out.println("Array is :");
	for(int i=0;i<s;i++){
	System.out.println(arr[i]);
	}
	}
}
