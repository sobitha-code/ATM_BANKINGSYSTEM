class Table{
synchronized static void printTable(int n){
System.out.println();
for(int i=1;i<=10;i++){
System.out.print("\t"+n*i);
try {
Thread.sleep(400);
}catch(Exception e){}
}
}
}
class MyThread1 extends Thread{
public void run() {
Table.printTable(1);
}
}
class MyThread2 extends Thread {
public void run(){
Table.printTable(10);
} }

public class StaticSynchronization {
	public static void main(String t[]) {
		MyThread1 t1=new MyThread1();
		MyThread2 t2=new MyThread2();
		t1.start();
		t2.start();
		}

}