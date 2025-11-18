package CoreJava;
//spl kind of func
//class name==const name
//sholdn't use any keyword
//const doesn't return anything 
public class Constractor {
	int rno;//class variable
	String name;
	
	void display() {
		System.out.println("Student reg number is: "+rno+" Name is: "+name);
	}
	Constractor(){
		System.out.println("This is Constractor");
	}
	Constractor(int x){
		System.out.println("This is Single arg Constractor"+x);
	}
	Constractor(int rno,String name){
		this.rno=rno;
		this.name=name;
	}
	
	public static void main(String[] args) {
		Constractor ob=new Constractor();
		Constractor ar1=new Constractor(10);
		Constractor ar2=new Constractor(20,"Sujiee");	
		ar2.display();
	}
}

