package Practice;

public class inefacereferancemethodCall {
	public static void main(String[] args) {
		
	ClassA obj=new ClassA();
	InterfaceA iobj=obj.meth1();
	iobj.msg1();
	}

}
interface InterfaceA{
	void msg1();
}
class ClassA{
	InterfaceA meth1() {
		
		return new InterfaceA()
				{
			public void msg1() {
				System.out.println("Java");
			}
		};
		
	}
}
