public class JavaTrainingAndPlacements {
  public static void main(String args[]){
    String s="Sobitha";
    String w="sobitha";
    System.out.println(s.length());
    System.out.println(s.charAt(1));
    System.out.println(s.toLowerCase());
    System.out.println(s.equals(w));
    System.out.println(s.equalsIgnoreCase(w));
    System.out.println(s.toUpperCase());
    System.out.println(s.contains(s));
    System.out.println(s.startsWith(s));
    System.out.println(s.endsWith(s));
    System.out.println(s.substring(0,7));
    System.out.println(s.indexOf(2));
    System.out.println(s.lastIndexOf(2));
    System.out.println(s.replace("S","o"));
    System.out.println(s.trim("S"));
  }
}