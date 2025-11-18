package CoreJava;
// local.v,class.v,static.v

public class VariableTypes {

	int x=10;//class variable
	String name="Suji";
	static int staticvar=100;//static.v
	
	void add() {
		int a=10+20;//local variable ,access within a block
		System.out.println("local variable: "+a);
		System.out.println("class variable: "+x);
	}
	static void sub() {
		System.out.println("Static method");
	}
	
	public static void main(String[] args) {		
		VariableTypes ob=new VariableTypes();
		ob.add();
		System.out.println("class variable: "+ob.name);
		System.out.println("Static variable:"+staticvar);//static.v ,without using obj we can access them directly
		ob.sub();
		
	}
	
}
