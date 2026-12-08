import java.util.*;
public class loops1 {
  public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter number of times:");
    int n=sc.nextInt();
    for(int i=1;i<=n;i++){
        if(i%10==0){
          System.out.println("Hema");
          continue;
        }
        System.out.println("Sobi");
      }
    }
  }