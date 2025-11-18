package CoreJava;

public class DataTypes {
	//primitive and non-primitive
	//primitive->8 types
	
	public static void main(String[] args) {
		byte b=127; //1B-> 8 bits -> 0 to 255 ->-128 to +127
		short s=5000; //2B-> 16 bits, range-> -32,768 to 32,767
		int i=120000; //4B-> 32 bits, range-> -2,147,483,648 to + -2,147,483,647
		long l=1222884634; //8B -> 64 bits
		//float f=10.5f;
		float f=1223256629.233398764539273f; //4B -> 32 bits
		double d=327864283.34876; //8B ->64 bits
		char c='a'; //2B -> 16 bits range -> 0 to 65,535 no negative,because char is unsigned
		boolean bl=true; //1 or 0 (1 bit)
		
		System.out.println("Primitive data types");
		System.out.println("this is byte data type:"+b);
		System.out.println("this is short data type:"+s);	
		System.out.println("this is int data type:"+i);
		System.out.println("this is long data type:"+l);
		System.out.println("this is float data type:"+f);
		System.out.println("this is double data type:"+d);
		System.out.println("this is char data type:"+c);
		System.out.println("this is boolean data type:"+bl);	
		
	}
}
