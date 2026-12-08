public class SingleLevelInheritance {
  class A{
 int i=10;
 void display(){
  System.out.println("I am in A class.");
  System.out.println(i);
 }
  }
  class B{
    int j=20;
    void show(){
      System.out.println("I am in B class.");
      System.out.println("i value:"+i);
      System.out.println("j value:"+j);
    }
  }
  public static void main(String args[]){
      B obj=new B();
      obj.display();
      obj.show();
  }
}