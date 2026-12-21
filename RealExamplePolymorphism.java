class Payment
{
	public void payment()
	{
		System.out.println("payment processing");
	}
}
class upi extends Payment
{
	public void payment(){
		System.out.println("upi payment");
	}
}
class credit extends Payment
{
	public void payment(){
		System.out.println("credit payment");
	}
}
  
 class RealExamplePolymorphism 
{
	public static void main(String[] args) 
	{
		Payment p;
		 p=new upi();
		p.payment();
		p=new credit();
		p.payment();
		
		

	
	}
}
