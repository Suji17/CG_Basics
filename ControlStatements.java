package CoreJava;
//controlling flow of execution
//->1.conditional stmt->if,if else,if else if,switch,nested if
//->2.looping->while,do while,for,for each
import java.util.*;
public class ControlStatements {
	public static void main(String[] args) {
//		int x=10;
//		System.out.println((x%2==0?"Even number ":"Odd number "));//ternary operator
//		
//		//simple if
//		if(x>15) System.out.println("Greater");
//		
//		//else if
//		else if(x>5 && x>8) System.out.println("greater than 5 and 8");
//		
//		//if else
//		else System.out.println("Lesser");
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your marks: ");
		int marks=sc.nextInt();
		if(marks>=85 && marks<=100) System.out.println("A+");
		else if(marks>=75 && marks<=84) System.out.println("A");
		else if(marks>=65 && marks<=74) System.out.println("B+");
		else if(marks>=55 && marks<=64) System.out.println("B");
		else if(marks>=45 && marks<=54) System.out.println("C");
		else if(marks>=35 && marks<=44) System.out.println("Pass");
		else System.out.println("Fail");
		sc.close();
	}
}
