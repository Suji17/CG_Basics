package CoreJava;

public class ExceptionHandling {

	public static void main(String[] args) {
		System.out.println("starting..");
		System.out.println("hello world");
		System.out.println("exception topic");
		
		int x=10;
		System.out.println(x);
		try {
			int div=x/0;
			System.out.println("divtion is "+div);
		}catch(Exception e) {
			System.out.println("we can't divide number by 0 "+e);
		}
		finally {
			System.out.println("it's a finally block");
		}
		System.out.println("solving exception");
		System.out.println("end of exception");

	}

}
