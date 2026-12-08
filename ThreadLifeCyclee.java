
  ThreadLifeCycle:
public class ThreadLifeCyclee extends Thread{
public void run()
{
	try {
		System.out.println("Thread is running");
		Thread.sleep(2000);
		System.out.println("Thread is running again");
	}
	catch(InterruptedExceptionie)
	{
		System.out.println(ie);	
		
	}
}
	public static void main(String[] args) throws Exception{
		ThreadLifeCycle t=new ThreadLifeCycle();
		System.out.println("After creating thread:"+t.getState());
		t.start();
		System.out.println("After starting thread:"+t.getState());
		Thread.sleep(500);
		System.out.println("while thread is sleeping:"+t.getState());
		t.join();
		System.out.println("after threading completing the task:"+t.getState());
				
			}

}