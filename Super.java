class A
{
	public A(){
		System.out.println("it is A");
	}
	public A(int n){
		System.out.println("it is A And INt n");//every constructor having an super class by default
                                                //then it is called super default constructor if tou want call paramterisized constructor 
												//then pass an arguments in super class
	}
}
class B extends A{
	public B(){
		System.out.println("it is b");
	}
	public B(int n){
		super(6);
		System.out.println("it is an b int parameter");
	}
}

class Super 
{
	public static void main(String[] args) 
	{
		B obj=new B(10);
		
	}
}
