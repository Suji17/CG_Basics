package CoreJava;

public class ForLoop {
	public static void main(String[] args) {
		//initialization,condition,inc/dec
		int a=0;
		for(int i=1;i<=10;i++) {
			System.out.println(i);
			a=a+i;
		}
		System.out.println("Sum"+a);
	}
}
