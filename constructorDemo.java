public class constructorDemo {
  int x,y,z;
  constructorDemo()//default constructor
  {
   x=10;
   y=20;z=30;
  }
  constructorDemo(int a,double b){
    System.out.println("a value is:"+a);
    System.out.println("b value is:"+b);
  }
  public static void main(String args[]){
    constructorDemo obj=new constructorDemo();
    constructorDemo obj1=new constructorDemo(52,23.9);
    System.out.println("x value is:"+obj.x);
    System.out.println("y value is:"+obj.y);
    System.out.println("z value is:"+obj.z);
  }
}
