package CoreJava;
//-> A method is a block of code that performs a specific task.
//-> It helps us reuse code, making programs easier to write and manage. 
//1️ Predefined Method
//These are built-in methods that already exist in Java's libraries. We can directly use them without writing their code
//2️ User-defined Method
//Methods written by us (programmers) to do specific tasks. You can add your own logic inside.
//4 type declaration 
//->1.w/o rtn type and w/o arg,2.w/o rtn type and with arg,3.with rtn type and w/o arg,4.with rtn type and with arg

public class Methods {
	
	void example() //w/o rtn,w/o args
	{
		System.out.println("It's a example method for w/o rtn type & w/o args");
	}
	
	public void operation(int a,int b)//w/o rtn type,with arg
	{
		System.out.println("It's a example method for w/o rtn type & with args");
		System.out.println("a+b: "+(a+b));
		System.out.println("a-b: "+(a-b));
		System.out.println("a*b: "+(a*b));
		System.out.println("a/b: "+(a/b));
		System.out.println("a%b: "+(a%b));
	
	}
	
	int fun() //with rtn,w/o args
	{
		int x=10,y=11;
		return x+y;
	}
	
	double sqrt(int x) //with rtn,with args
	{
		return Math.sqrt(x);
	}
		
	public static void main(String[] args) {
		Methods m=new Methods();
		System.out.println("Methods...");
		m.example();
		m.operation(10,20);
		System.out.println("Square root: "+m.sqrt(9));
		System.out.println("Fun Method:"+m.fun());
		
		
	}		
}

