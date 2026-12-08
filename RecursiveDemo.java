import java.util.*;
  class RecursiveDemo
  {
    int factorial(int x)
  {
  if(x==0||x==1)
    return 1;
  else
    return x*factorial(x-1);
  }
  public static void main(String args[])
  {
    Scanner sc=new Scanner(System.in);
    RecursiveDemo obj=new RecursiveDemo();
    System.out.println("enter n value:");
    int n=sc.nextInt();
    int ans=obj.factorial(n);
    System.out.println("factorial of "+n+" is : "+ans);
  }
}