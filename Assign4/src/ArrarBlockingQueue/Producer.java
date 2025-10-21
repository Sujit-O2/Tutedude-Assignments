package ArrarBlockingQueue;

import java.util.concurrent.BlockingQueue;

public class Producer implements Runnable {
	
	int product_no=0;
	BlockingQueue<Integer> Product_List;
	public Producer(BlockingQueue<Integer> Product_List) {
		this.Product_List=Product_List;
		
	}
	
	
		

	@Override
	public void run() {
		while(true) {
			try {
				synchronized (Product_List) {
					product_no++;
					System.out.println("Added a Product! "+product_no);
					Product_List.put(product_no);
				}
				
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		
		
	}

}
