package ProducerConsumerProblemWaitAndNotify;

import java.util.ArrayList;
import java.util.List;

public class pratice {


	public static void main (String args[]) {
		List<Integer> Product_List=new ArrayList<Integer>();
		Thread t1=new Thread(new Producer(Product_List));
		Thread t2=new Thread(new Consumer(Product_List));
		t2.start();
		t1.start();
	}
}
