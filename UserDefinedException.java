package CoreJava;
import java.util.*;

class NumberException extends Exception{
	public NumberException() {
		super();
	}
	public NumberException(String s) {
		super(s);
	}
}

public class UserDefinedException 
{
	
	public static void ProcessInput(int n) throws NumberException
	{
		if(n<0) {
			throw new NumberException("Negative number is not allowed");
		}
		System.out.println("Input processed successfully....");
	}
	
	public static void main(String[] args) 
	{
			Scanner sc=new Scanner(System.in);
			try {
				System.out.println("Enter the positive number:");
				int n=sc.nextInt();
				ProcessInput(n);
			}catch(NumberException e) {
				System.out.println(e);
			}
		}
	
	
}


