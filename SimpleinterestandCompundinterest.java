import java.util.*;
public class SimpleinterestandCompundinterest {
  public static void main(String args[])
  {
    double s_i;
    double c_i;
    double amunt;
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter principle amount:");
    int p=sc.nextInt();
    System.out.println("Enter rate:");
    int r=sc.nextInt();
    System.out.println("Enter time:");
    int t=sc.nextInt();
    s_i=(p*t*r)/100;
    System.out.println("The simple interest is:"+s_i);
    amunt=p*Math.pow((1+(r/100)),t);
    c_i=amunt-p;
    System.out.println("The compound interest is:"+c_i);
  }
}
