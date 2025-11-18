package CoreJava;
import java.util.*;
//factorial with recursion
public class Factorial {
	
	static int fact(int n) 
	{
		return (n==1||n==0)?1:n*fact(n-1);
	}
	
	public static void main(String[] args) {	
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number: ");
		int f=sc.nextInt();
		System.out.println("Factorial of "+f+" is: "+fact(f));	
		sc.close();
	}
}
