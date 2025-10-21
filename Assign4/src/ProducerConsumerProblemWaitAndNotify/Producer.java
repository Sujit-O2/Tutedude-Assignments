package ProducerConsumerProblemWaitAndNotify;

import java.util.List;

public class Producer implements Runnable {
	int limit= 5;
	int product_no=0;
	List<Integer> Product_List;
	public Producer(List<Integer> Product_List) {
		this.Product_List=Product_List;
		
	}
	public void seeProduct(int product_no)throws InterruptedException {
		synchronized (Product_List) {
			while(Product_List.size()==limit) {
				System.out.println("Demand Overload!");
				Product_List.wait();
			}
			
		}
		synchronized (Product_List) {
			System.out.println("New Product: "+product_no);
			Product_List.add(product_no);
			Thread.sleep(200);
			Product_List.notify();
			
			
		}
	}

	@Override
	public void run() {
		while(true) {
			try {
				product_no++;
				seeProduct(product_no);
			} catch (Exception e) {
				// TODO: handle exception
			}
		}
		
		
	}

}
