import java.util.*;
class Authentication{
  void display(){
    String a[]={"12345678901","12345678912","12345678913","12345678914","12345678915"};
    String k[]={"1257","1397","5732",""}
    int Balance=10000;
    boolean verified=false;
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter Account number:");
    String n=sc.next();
    if(accountnumber.equals(n)){
      System.out.println("Verified account number.");
      verified=true;
  }
    if(!n.equals(accountnumber)){
      System.out.println("Account number is invalid.");
       for(int i=1;i<=2;i++){
          System.out.println("Enter Account number:");
          String p=sc.next();
          if(p.equals(accountnumber)){
          System.out.println("Verified account number.");
          verified=true;
          break;
          }
          else{
          System.out.println("Account number is invalid.");
          }
          if(i==2){
            System.out.println("Card Blocked.");
          }
        }
      }
      if(verified){
      System.out.println("Enter your pin.");
      String p=sc.next();
      if(p.equals(pin)){
        System.out.println("Verified pin.");
      }
      if(!p.equals(pin)){
      System.out.println("Pin is invalid.");
       for(int i=1;i<=2;i++){
          System.out.println("Enter Pin:");
          String pinn=sc.next();
          if(pinn.equals(pin)){
          System.out.println("Verified pin.");
          break;
          }
          else{
          System.out.println("pin is invalid.");
        }
        if(i==2){
            System.out.println("Card Blocked.");
          }
      }
    }
    }
    System.out.println("1.Check Balance");
    System.out.println("2.Deposit Money");
    System.out.println("3.Withdraw Money");
    System.out.println("4.Mini Statement");
    System.out.println("5.Change Pin.");
    System.out.println("6.Exit");
    System.out.println("Enter your choice:");
    int choice=sc.nextInt();
    switch(choice){
      case 1:
        System.out.println("Your current balance is:"+Balance);
        break;
      case 2:
        System.out.println("Deposite Money");
        System.out.println("Enter amount to be deposited:");
        int neww=sc.nextInt();
        Balance=Balance+neww;
        System.out.println("Money Deposited Successfully!");
        break;
      case 3:
        System.out.println("Withdraw Money:");
        System.out.println("Enter money to be withdrawn:");
        int t=sc.nextInt();
        Balance=Balance-t;
        System.out.println("Money Withdrawn Successfully!");
        break;
    }
  }
}
public class atmproject {
  public static void main(String args[]){
    Authentication obj=new Authentication();
    obj.display();
  }
}