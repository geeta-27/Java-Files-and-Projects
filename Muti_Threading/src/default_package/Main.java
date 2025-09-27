package default_package;

public class Main {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		MyThread thread1=new MyThread();
		
		MyRunnable runnable=new MyRunnable();
		Thread thread2=new Thread(runnable);
		
//		thread1.setDaemon(true);
//		thread2.setDaemon(true);
		
		thread1.start();
		//thread1.join();
		thread2.start();
		
		System.out.println(10/0);

	}

}
