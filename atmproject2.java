import java.util.*;
import java.util.Random;
class atmproject{
  HashMap<String,String> collectionn=new HashMap<>();
  HashMap<String,Long> amountt=new HashMap<>();
  String accntnummm="";
  Scanner sc=new Scanner(System.in);
  void display(){
  Random r=new Random();
  boolean verified=false;
  boolean nextt=false;
  collectionn.put("12345678901","1570");
  collectionn.put("12345678902","2825");
  collectionn.put("12345678903","2746");
  collectionn.put("12345678904","1927");
  collectionn.put("12345678905","3947");
  amountt.put("12345678901",7000L);
  amountt.put("12345678902",9000L);
  amountt.put("12345678903",1000L);
  amountt.put("12345678904",10000L);
  amountt.put("12345678905",3000L);
  System.out.println("------------------ATM------------------");
  System.out.println("1.Create Account");
  System.out.println("2.Continue with Existing Account");
  System.out.println("Enter your choice:");
  String choice=sc.next();
  if(!choice.equals("1") && !choice.equals("2")){
    throw new InputMismatchException("Choice must be 1 or 2");
  }
  if(choice.equals("1")){
  System.out.println("-------------CREATE ACCOUNT------------");
 do {
    accntnummm=String.valueOf(10000000000L+r.nextInt(900000000));
  } while(collectionn.containsKey(accntnummm));
  System.out.println("Your Account Number is:");
  System.out.println(accntnummm);
  System.out.println("Enter Pin:");
  String pinn=sc.next();
  if(pinn.length()==4 && Character.isDigit(pinn.charAt(0)) && Character.isDigit(pinn.charAt(1)) &&
     Character.isDigit(pinn.charAt(2)) && Character.isDigit(pinn.charAt(3))){
    System.out.println("Pin Verified");
     System.out.println("Thank You!");
     nextt=true;
     collectionn.put(accntnummm,pinn);
     amountt.put(accntnummm,0L);
  }
  else{
    for(int i=1;i<=3;i++){
      System.out.println("Pin should contain 4 numbers.Try again!");
      System.out.println("Enter Pin:");
      String pinnn=sc.next();
      if(pinnn.length()==4 && Character.isDigit(pinnn.charAt(0)) && Character.isDigit(pinnn.charAt(1)) &&
         Character.isDigit(pinnn.charAt(2)) && Character.isDigit(pinnn.charAt(3))){
      System.out.println("Pin Verified");
      System.out.println("Thank You!");
      collectionn.put(accntnummm,pinnn);
      amountt.put(accntnummm,0L);
      nextt=true;
      break;
  }
  else{
    if(i==3){
      System.out.println("Try Someother time");
    }
    continue;
  }
    }
  }
  }
  else{
    System.out.println("-----CONTINUE WITH EXISTING ACCOUNT----");
    System.out.println("Enter Account Number:");
    accntnummm=sc.next();

    if(collectionn.containsKey(accntnummm)){
        System.out.println("Account Number Verified");
        verified=true;
    }
    else{
        for(int i=1;i<=3;i++){
            System.out.println("Account Number Invalid");
            System.out.println("Enter Account Number:");
            accntnummm=sc.next();

            if(collectionn.containsKey(accntnummm)){
                System.out.println("Account Number Verified");
                verified=true;
                break;
            }
            else{
                if(i==3){
                    System.out.println("Account Number doesnt exist.Try later");
                }
            }
        }
    }
    if(verified){
    String savedPin=collectionn.get(accntnummm);

    for(int i=1;i<=3;i++){
        System.out.println("Enter Pin:");
        String pinnnn=sc.next();

        if(savedPin!=null && savedPin.equals(pinnnn)){
            System.out.println("Pin Verified");
            nextt=true;
            break;
        }
        else{
            System.out.println("Invalid Pin");
            if(i==3){
                System.out.println("Card Blocked!");
            }
            else{
                System.out.println("Try Again!");
            }
        }
    }
}


  }

          if(nextt){
        int numbe;
        ArrayList<String> transfer=new ArrayList<>();
        do{
    System.out.println("1.Check Balance");
    System.out.println("2.Deposit Money");
    System.out.println("3.Transfer Money");
    System.out.println("4.Mini Statement");
    System.out.println("5.Exit");
    System.out.println("Enter a number:");
    numbe=sc.nextInt();
    switch(numbe){
      case 1:System.out.println("1.Check Balance");
      System.out.println("Your amount is:"+amountt.get(accntnummm));
      break;
      case 2:System.out.println("Deposit Money");
      System.out.println("Enter money:");
      int mon=sc.nextInt();
      if(mon<=0){
        System.out.println("Can't occur");
        break;
      }
      Long mone=amountt.get(accntnummm);
      Long monee=mone+mon;
      amountt.put(accntnummm,monee);
      transfer.add("Deposited Amount:"+mon);
      System.out.println("Money Deposited Successfully!");
      break;
      case 3: 
      System.out.println("Transfer Money");
      System.out.println("Enter Money:");
      mon=sc.nextInt();
      if(mon<=0){
        System.out.println("Can't occur.");
        break;
      }
      Long moneeee=amountt.get(accntnummm);
      if(moneeee<mon){
        System.out.println("Transaction Failed.Insufficient Amount");
      }
      else{
      System.out.println("Enter Account Number You Want To Transfer");
      for(int i=1;i<=3;i++){
      String accountnum=sc.next();
      if(accntnummm.equals(accountnum)){
        System.out.println("Can not be transfered to same account");
        break;
      }
      else if(collectionn.containsKey(accountnum)){
      Long moneee=moneeee-mon;
      amountt.put(accntnummm,moneee);
      System.out.println("Account Number Verified");
      Long moneeeee=amountt.get(accountnum);
      Long moneeeeeee=moneeeee+mon;
      amountt.put(accountnum,moneeeeeee);
      transfer.add("Transfered Amount:"+mon);
      System.out.println("Money Transfered Successfully!");
      break;
      }
      else{
        System.out.println("Account Number is Invalid");
      }
      }
      }
      break;
      case 4:System.out.println("Mini Statement");
      System.out.println("Your Account Number:"+accntnummm);
      System.out.println("Your Balance is:"+amountt.get(accntnummm));
      System.out.println("Your Transactions:");
      int size=transfer.size();
      if(size==0){
        System.out.println("No Transactions");
      }
      for(int i=Math.max(0,size-5);i<size;i++){
        System.out.println(transfer.get(i));
      }
      break;
      case 5:
      if(numbe==5){
        System.out.println("Thank you!");
        return;
      }
      break;
      default:
        System.out.println("Invalid Choice!");
    }
  }while(numbe!=5);
      }
      sc.close();
}
}
class atmproject2{
  public static void main(String args[]){
    atmproject obj=new atmproject();
    obj.display();
  }
}