package ProducerConsumerProblemWaitAndNotify;

import java.util.List;

public class Consumer implements Runnable{

	List<Integer> Product_List;
	 public Consumer(List<Integer> Product_List) {
		this.Product_List=Product_List;
		
	}
	 public void TakeProduct() throws InterruptedException {
		 synchronized (Product_List) {
			 while(Product_List.isEmpty()) {
				 System.out.println("No Product to Take");
				 Product_List.wait();
			 }
			
		}
		 synchronized (Product_List) {
			Thread.sleep(2000);
			System.out.println("Taken Product "+Product_List.remove(0));
			Product_List.notify();
		}
	 }
	@Override
	public void run() {
		while(true) {
		try {
			TakeProduct();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		}
	}
}
