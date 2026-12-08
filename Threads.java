public class Threads implements Runnable{
  public void run(){
    System.out.println("running thread name is:"+Thread.currentThread().getName());
    System.out.println("running thread priority is:"+Thread.currentThread().getPriority());
  }
  public static void main(String args[]){
    Threads task
  }
}