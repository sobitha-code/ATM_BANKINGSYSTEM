import java.util.*;
public class OneDArraytoFunction {
  void read(int a[])
  {
    Scanner sc=new Scanner(System.in);
    for(int i=0;i<a.length;i++)
    {
      System.out.println("Enter element at index:"+i);
      a[i]=sc.nextInt();
    }
  }
  void display(int a[])
  {
    for(int i=0;i<a.length;i++)
    {
      System.out.println("element at index:"+i);
      System.out.println(a[i]);
    }
  }
  public static void main(String args[])
  {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter size of array:");
    int size=sc.nextInt();
    int[] a= new int[size];
    OneDArraytoFunction obj=new OneDArraytoFunction();
    obj.read(a);
    System.out.println("elements in given array are:");
    obj.display(a);
  }
  }