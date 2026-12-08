public class HirarichalInheritance {
    class A{
			int i=10;
			void display() {
			System.out.println("I am in A class Display.");
		}
		}
		class B extends A{
			int j=20;
			void show() {
				System.out.println("I am in B class show");
				System.out.println("i value:"+i);
				System.out.println("j value:"+j);
			}
		}
		class C extends A{
			int k=30;
			void project() {
				System.out.println("I am in C class project");
				System.out.println("i value:"+i);
				System.out.println("k value:"+k);
			}
		}
	public static void main(String args[]) {
      B obj=new B();
      obj.display();
			obj.show();
			C obj=new C();
			obj.display();
			obj.project();
		}
	}