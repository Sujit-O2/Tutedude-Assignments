package src.sujit;

public class th2 extends Thread {
	static thread1 tt=null;
	

	
	public th2(thread1 t) {
		this.tt=t;
	}
	@Override
	public void run() {
		
		
		for(int i=0;i<10;i++) {
			System.out.println(tt.cyy()+" "+Thread.currentThread().getName());
			try {
				Thread.sleep(200);
			} catch (Exception e) {
				// TODO: handle exception
			}
		}
	}
	
	
		
	
	public static void main(String args []) {
		tt=new thread1();
		th2 t = new th2(tt);
		t.start();
		try {
			t.join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		th2 t2=new th2(tt);
		t2.start();
	
	}
	

}
