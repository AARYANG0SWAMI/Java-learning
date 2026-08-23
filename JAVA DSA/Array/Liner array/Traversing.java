import java.util.Scanner;
class Traversing{
	public static void traverse(int[]arr,int N){
	System.out.println("Array is: ");
	for(int i = 0;i<N;i++){
	System.out.println(arr[i]);
	}
	}
	public static void main(String[] args){
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter the size of array");
	int N = sc.nextInt();
	int[] arr = new int[N];
	System.out.println("Enter the array elements: ");
	for(int i =0;i<N;i++){
	arr[i] = sc.nextInt();
	}
	traverse(arr,N);
	sc.close();
}
}	

