class A
{
	public A(){
		System.out.println("it is A");
	}
	public A(int n){
		this();
		System.out.println("it is A And INt n");
}
}
class B extends A{
	public B(){
		super(9);
		System.out.println("it is b");
	}
	public B(int n){
		this();
		
		System.out.println("it is an b int parameter");
	}
}

class ThisKeyWord 
{
	public static void main(String[] args) 
	{
		B obj=new B(0);
	}
}
