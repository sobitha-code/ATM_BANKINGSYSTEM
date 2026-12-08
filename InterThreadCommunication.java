import javax.sound.sampled.SourceDataLine;

class Customer{
  int amount=10000;
  Synchronized void withdraw(int amount){
    if(this.amount<amount){
      System.out.println("Insufficient Funds..");
      try{
        wait();
      }
      catch(Exception e){
        System.out.println(e);
      }
      this.amount=this.amount-amount;
      System.out.println("withdraw is completed");
      System.out.println("Balance amount is:"+this.amount);
    }
    Synchronized void deposit(int amount){
      System.out.println("we are depositing an amount.");
      this.amount=this.amount+amount;
      System.out.println("after deposit balance is:"+this.amount);
      notify();
    }
  }
}
public class InterThreadCommunication {
  public static void main(String args[]){
      Customer objj=new Customer();
      new Thread(){
        public void run(){
          objj.withdraw(17000);
        }
      }.start();
      new Thread(){
        public void run(){
          objj.deposit(30000);
        }
      }.start();
  }
}