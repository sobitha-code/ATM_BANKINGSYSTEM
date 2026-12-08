public class producerconsumer {
  public static void main(String args[]){
    int p=3;
    for(int i=1;i<=3;i++){
      for(int j=1;j<=p;j++){
        System.out.print("*");
      }
      p=p-1;
      System.out.println(" ");
    }
  }
}