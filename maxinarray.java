public class maxinarray {
  public static void main(String args[]){
    int[] a={23,4,13,5,76,9};
    int max=a[0];
    for(int i=1;i<=4;i++){
      if(max<a[i]){
        max=a[i];
      }
    }
    System.out.println(max);
  }
}