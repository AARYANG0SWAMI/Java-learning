class First{
	public static int  count = 0;
	static void fun(){
		System.out.println(count);
		count++;
		if(count == 4 )
			return;
		fun();
		}
	public static void main(String[] args){
		fun();
	}
	}
// Recursion/Recursion Tree
// Base Case
// Stack Overflow

