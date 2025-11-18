package CoreJava;

public class MultiCatchException {
	public static void main(String[] args) {
		int x=10;
		int[] arr= {1,2,3,3};
		try {
			System.out.println(arr[5]);
			int div=x/0;
			System.out.println(div);
		}catch(ArithmeticException e) {
			System.out.println(e);
		}catch(ArrayIndexOutOfBoundsException e) {
			System.out.println(e);
		}
}
}
