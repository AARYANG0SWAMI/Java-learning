import java.util.Scanner;

class StarPyramid{
/*
	static void starpyramid(int n){
		for(int i=1 ;i<=n;i++){
			for(int j=0;j<n-i;j++){
				System.out.println();
				for(int k=1;k<=(2*i-1);k++){
				System.out.print("* ");
				}
			}
		System.out.println();

		}
} */
static void starpyramid(int n){
        int i,j,k;
        for(i=1;i<=n;i++){
                for(j=1;j<=n-i;j++)
                System.out.print("  ");
                for(k=1;k<=(2*i-1);k+=1)
                System.out.print("* ");
	System.out.println();
        }
}
	
	public static void main(String[] args){
	Scanner sc = new Scanner(System.in);
	System.out.print("Enter the value of n : ");
	int n = sc.nextInt();
	starpyramid(n);
	}
}
