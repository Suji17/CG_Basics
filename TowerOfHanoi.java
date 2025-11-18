package CoreJava;

public class TowerOfHanoi {
	public static void solveHanoi(int n,char source,char mid,char destination) {
		if(n==1) {
			System.out.println("Move disk 1 from "+source+" to "+destination);
			return;
		}
		
		solveHanoi(n-1,source,destination,mid);
		System.out.println("Move disk "+n+" from "+source+" to "+destination);
		
		solveHanoi(n-1,mid,source,destination);
	}
	public static void main(String[] args) {
		int numDisks=3;
		solveHanoi(numDisks,'A','B','C');
	}
}
