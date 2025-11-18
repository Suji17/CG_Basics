package CoreJava;
/*An interface in Java is a contract that defines what methods a class should implement, 
without saying how they should work.*/

public interface MyInterface {
	final int x=100;
	public abstract void get();/* Variables in interfaces are always public, static, and final
	Methods are public and abstract by default*/
	void put();
	
}
