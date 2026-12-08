import java.util.*;
public class CelciusToFahrenhiet {
  public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter Fahrenhiet:");
    double fahrenhiet=sc.nextDouble();
    double Celcius=((9/5)*fahrenhiet)+32;
    System.out.println(Celcius);
  }
}