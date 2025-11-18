package CoreJava;
//while loop → first checks condition, then executes.
//do-while loop → first executes the block at least one time, then checks condition.
//That means even if condition is false, the loop will run once.

public class DoWhile {
	public static void main(String[] args) {
		//while
		int n=1;
		System.out.println(n);
		while(n<=10) {
			System.out.println("printing while loop.."+n);
			n++;
			System.out.println(n);
		}
		
		//do while
		int a=0;
		do {
			System.out.println("printing do while loop.."+a);
			a++;
		}while(a>=10);
	}
}
