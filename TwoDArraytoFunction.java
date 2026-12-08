import java.util.*;
public class TwoDArraytoFunction {
  void read(int a[][]){
    Scanner sc=new Scanner(System.in);
  for(int i=0;i<a.length;i++){
    for(int k=0;k<a[i].length;k++){
    System.out.println("Enter the element"+k+"with base value as"+i);
    a[i][k]=sc.nextInt();
  }
}
}
  void display(int a[][]){
    Scanner sc=new Scanner(System.in);
    for(int i=0;i<a.length;i++){
  System.out.println("Enter the element:"+i);
    int n=sc.nextInt();
  System.out.println("The base values are:"+n);
}
  for(int i=0;i<a.length;i++){
     for(int k=0;k<a[i].length;k++){
    System.out.println("The elements are:");
    System.out.println(a[i][k]);
     }
  }
  }
  public static void main(String args[]){
  Scanner sc=new Scanner(System.in);
  System.out.println("Enter number of elements:");
  int s=sc.nextInt();
  System.out.println("Enter row size:");
  int p=sc.nextInt();
  int[][] a=new int[s][p];
  TwoDArraytoFunction obj=new TwoDArraytoFunction();
  obj.read(a);
  obj.display(a);
  }
}