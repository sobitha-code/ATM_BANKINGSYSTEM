public class AnonymousArray {
  public static void main(String[] args){
    printArray(new int[] {10,20,30,40,50});
  }
  public static void printArray(int[] arr) {
    System.out.println("Printing the anonymous array elements:");
    for(int i=0;i<arr.length;i++){
      System.out.println(arr[i]+"\t");
    }
  }
  
}
