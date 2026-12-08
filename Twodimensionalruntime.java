import java.util.*;
public class Twodimensionalruntime {
  public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter base size:");
    int bs=sc.nextInt();
    System.out.println("Enter row size:");
    int rs=sc.nextInt();
    int [] [] a=new int[bs][rs];
    System.out.println("Enter"+bs*rs+"number of elements:");
    for(int i=0;i<bs;i++)
    {
      for(int j=0;j<rs;j++)
      {
        System.out.println("Enter elements a["+i+"]+["+j+"]");
        a[i][j]=sc.nextInt();
      }
    }
    System.out.println("Elements in the 2D array are:");
    for(int i=0;i<bs;i++)
    {
      for(int j=0;j<rs;j++)
      {
        System.out.println(a[i][j]+"\t");
      }
      System.out.println();
    }
  }
}