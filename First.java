package CoreJava;
//calling non-static method with creating obj
public class First {
	void method() {
		System.out.println("Method calling");
	}
	public static void main(String[] args) {
		  First f=new First();
		  f.method();
		  
		  //operators ,unary operators
		  int a=200;
		  System.out.println("unary operation");
		  System.out.println(a);
		  System.out.println(a--);
		  System.out.println(a);
		  System.out.println(--a);
		  System.out.println(a);
		  
		  //arithmatic
		  System.out.println("arithmatic operation");
		  int x=10,y=20;
		  System.out.println(x+y);
		  System.out.println(x-y);
		  System.out.println(x*y);
		  System.out.println(x/y);
		  System.out.println(x%y);
	}
	//single line cmd
	/*multi line cmd*/
	/* *document cmd* */

}
