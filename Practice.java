package CoreJava;
import java.util.*;

public class Practice {
	public static void main(String[] args) {
		
//		
//		System.out.println("Enter your Nationality:");
//		String nation=sc.nextLine();
//		
//		if(nation.equalsIgnoreCase("Indian"))//accept in any case
//		{
//			System.out.println("Enter your age:");
//			int age=sc.nextInt();
//			if(age>=18) {
//				System.out.println("Your are eligible for Vote!!");
//				System.out.println("Vote for TVK :)");
//			}
//			else System.out.println("Your are not eligibled age for Vote!!");
//		}
//		else System.out.println("You are not Authorized for vote!!");	
//		sc.close();	
		
		//sum of n natural numbers
		System.out.println("Enter number: ");
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int sum=0;
		for(int i=n;i>=0;i--) {
			sum+=i;
		}
		System.out.println("Sum of "+n+" is: "+sum);
		sc.close();
	}
}
