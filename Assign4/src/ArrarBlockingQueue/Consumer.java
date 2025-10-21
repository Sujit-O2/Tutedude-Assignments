package ArrarBlockingQueue;

import java.util.concurrent.BlockingQueue;

public class Consumer implements Runnable{

	BlockingQueue<Integer> Product_List;
	 public Consumer(BlockingQueue<Integer> Product_List) {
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
			
				Thread.sleep(1000);
				System.out.println("Taken the product!"+Product_List.take());
				
			
			
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		}
	}
}
