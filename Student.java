class Student{
  String name;//Instance variable
  Student (String name){
    //'this.name' refers to the instance variable
    //while 'name' refers to the constructor parameter.
    this.name=name;
  }
  void display() {
    System.out.println("the name is:"+this.name);
  }
  public static void main(String args[]){
    Student s1=new Student("abc");
    s1.display();//Output: the name is: abc
    Student s2=new Student("def");
    s2.display();//Output: the name is: def
    };
  }