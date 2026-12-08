import java.util.*;
class trycatch {
  void show(){
  Scanner sc=new Scanner(System.in);
  System.out.println("Enter value of N:");
  try{
    int N=sc.nextInt();
    if(N>=0||N<0){
    System.out.println("number");
    }
  }
  catch(InputMismatchException ie){
    System.out.println("Error");
  }
  finally {
    sc.close();
    System.out.println("Came out");
  }
}
}
class demoo{
  public static void main(String args[]){
    System.out.println("heyy");
    trycatch obj=new trycatch();
    obj.show();
  }
}