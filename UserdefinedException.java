class MyException extends Exception{
  int ex;
  MyException(int x){
    ex=x;
  }
  public String toString(){
    return "MyException:["+ex+"] value is negative";
  }
}
public class UserdefinedException {
  static void sum(int a,int b)throws MyException{
    if(a<0)
      throw new MyException(a);
    else
      System.out.println(a+b);
  }
  public static void main(String args[]){
    try{
      sum(-10,10);
    }
    catch(MyException ma){
      System.out.println(ma);
    }
    finally{
      System.out.println("I am in finally block");
    }
  }
}