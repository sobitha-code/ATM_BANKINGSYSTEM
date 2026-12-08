public class callbyreference {
  static int x=10,y=20;
  void swap(callbyreference obj){
    int temp;
    temp=obj.x;
    obj.x=obj.y;
    obj.y=temp;
  }
  public static void main(String args[]){
    callbyreference obj=new callbyreference();
    System.out.println("Before Swapping:");
    System.out.println("x: "+x+"y: "+y);
    obj.swap(obj);
    System.out.println("After Swapping:");
    System.out.println("x: "+x+"y: "+y);
  }
}
