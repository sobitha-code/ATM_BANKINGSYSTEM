public class GCDemo {
  public static void main(String args[]){
    String s1=new String("Java");
    String s2=new String("Programming");
    s1=null;
    s2=null;
    System.gc();
    System.out.println("Garbage collection requested");
  }
}