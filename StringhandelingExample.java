public class StringhandelingExample {
  public static void main(String args[]){
    String name="JAVA PROGRAMMING";
    String s1="hello";
    String s2="hello";
    String joinstring,stringlower,stringupper;
    char ch=name.charAt(4);//returns the char value at the 4th index
    System.out.println(ch);
    System.out.println(s1.compareTo(s2));//0 because both are equal
    System.out.println(s1.equals(s2));//true because content and case is same
    System.out.println("string length is:"+s1.length());//5 is the length pf hello string
    stringlower=name.toLowerCase();
    System.out.println(stringlower);//javaprogramming
    stringupper=s1.toUpperCase();
    System.out.println(s1.trim()+"javaprogramming");//hellojavaprogramming
    //space between s1 contents and javaprogramming is removed
  }
}
