public class callbyvalue {
  static int x=10,y=20;
  void swap(int x,int y){
    int temp;
    temp=x;
    x=y;
    y=temp;
  }
  public static void main(String args[]){
    callbyvalue obj=new callbyvalue();
    System.out.println("before calling: ");
    System.out.println("x:"+x+   "y:"+y);
    obj.swap(x,y);
    System.out.println("after calling: ");
    System.out.println("x"+x   +"y:"+y);
  }
}