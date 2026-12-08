abstract class Faculty{
  void teach(){
    System.out.println("I am teaching java");
  }
  abstract void study();
}
class Sahil extends Faculty{
  void study(){
    System.out.println("studying");
  }
}
public class AbstractDemo {
  public static void main(String args[]){
    Sahil obj=new Sahil();
    obj.study();
    obj.teach();
  }
}
