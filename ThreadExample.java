package CoreJava;
import java.util.*;

public class ThreadExample extends Thread{
	public void run() {
		for(int i=0;i<1;i++) {
			System.out.println("This is run method: "+i+ Thread.currentThread());
		}
	}
	public static void main(String[] args) {
		ThreadExample t=new ThreadExample();
		ThreadExample t1=new ThreadExample();
		t.start();
		System.out.println("Name of the thread "+t.getName());
		System.out.println("ID of the thread "+t.getId());
		System.out.println("Priority of thread "+t.getPriority());
		t.setName("abc");
		System.out.println("Name of the thread "+t.getName());
		t.setPriority(MIN_PRIORITY);
		System.out.println("Priority of thread "+t.getPriority());
		t.run();
		
		
	}
}
