import java.io.*;
public class CheckedUnchecked {
  public static void main(String args[]){
    try{
      int a=10/0;
    }
    catch(ArithmeticException e){
      System.out.println("Unchecked Exception");
    }
    try{
      FileReader f=new FileReader("abc.txt");
      System.out.println("File opened");
    }
    catch(IOException ie){
      System.out.println("Checked Exception");
    }
  }
}