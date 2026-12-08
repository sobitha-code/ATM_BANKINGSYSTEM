ThreadLifeCycle;
public class ThreadLifeCycle extends Thread {
  public void run(){
    try{-----
      System.out.println("Thread is running");
      Thread.sleep(2000);
      System.out.println("Thread is running again");
    }
    catch(InterruptedExeception ie){
      System.out.println(ie);
    }
  }
  public static void main(String[] args)throws Exception{
    ThreadLifeCycle t=new ThreadLifeCycle();
    System.out.println("After starting thread:"+t.getState());
  t.start();
  System.out.println("After starting Thread:"+t.getState());
  }
}