Synchronized method:
class First
{
	synchronized public void display(String msg)
	{
		System.out.print("["+msg);
		try
		{
			Thread.sleep(2000);
		}
		catch(InterruptedExceptionie)
		{
			System.out.println("error is:"+ie);
			
		}
		System.out.print("]");
		}
		
	}
class Second extends Thread
{
	String s;
	First f;
	Second(First fp,String str)
	{
		f=fp;
		s=str;
		start();
		
	}
	public void run()
	{
		f.display(s);
	}
}
public class SynchronizedMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		First fobj=new First();
		Second s1=new Second(fobj,"welcome");
		Second s2=new Second(fobj,"new");
		Second s3=new Second(fobj,"programming");
	}
}