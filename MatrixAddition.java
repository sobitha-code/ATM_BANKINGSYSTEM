import java.lang.classfile.TypeAnnotation.SupertypeTarget;
import java.util.*;
class MatrixAddition{
  public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter number of rows in matrix1:");
    int row_size1=sc.nextInt();
    System.out.println("Enter number of columns in matrix1:");
    int column_size1=sc.nextInt();
    System.out.println("Enter number of rows in matrix2:");
    int row_size2=sc.nextInt();
    System.out.println("Enter numbers of columns in matrix2:");
    int column_size2=sc.nextInt();
    if(row_size1!=row_size2 || column_size1!=column_size2){
      System.out.println("Matrix addition not possible");
    }
    int[][] a=new int[row_size1][column_size1];
    for(int i=0 ;i<row_size1;i++){
      for(int j=0;j<column_size1;j++){
        System.out.println("Enter "+(i+1)+"and"+(j+1)+"element in matrix1:");
        a[i][j]=sc.nextInt();
            }
    }
    int[][] b=new int[row_size2][column_size2];
    for(int i=0;i<row_size2;i++){
      for(int j=0;j<column_size2;j++){
        System.out.println("Enter"+(i+1)+"and"+(j+1)+"elements in matrix2:");
        b[i][j]=sc.nextInt();
      }
    }
        System.out.println("The matrix after matrix addition is:");
    int[][] c=new int[row_size1][column_size1];
    for(int i=0;i<row_size1;i++){
      for(int j=0;j<column_size1;j++){
        c[i][j]=a[i][j]+b[i][j];
                System.out.print(c[i][j]+" ");
      }
       System.out.println();
    }
  }
}