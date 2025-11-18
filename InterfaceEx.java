package CoreJava;
//Interface - shows only what to do, not how to do
public class InterfaceEx implements MyInterface{
	public void get() {
		System.out.println("get method");
	}
	public void put() {
		System.out.println("put method");
	}
	public static void main(String[] args) {
		InterfaceEx ob=new InterfaceEx();
		ob.get();
		ob.put();
		System.out.println("x: "+ob.x);
	}
}
