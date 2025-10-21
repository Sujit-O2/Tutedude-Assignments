package ArrarBlockingQueue;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
public class pratice {


	public static void main (String args[]) {
		BlockingQueue<Integer> Product_List=new ArrayBlockingQueue<Integer>(5);
		Thread t1=new Thread(new Producer(Product_List));
		Thread t2=new Thread(new Consumer(Product_List));
		t2.start();
		t1.start();
	}
}
