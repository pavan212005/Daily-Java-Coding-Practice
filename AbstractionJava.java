abstract class car
{
	public abstract void fly();
	public abstract void drive();
	public void car(){
		System.out.println(" it is go");
	}
}

 class wargon extends car
{
	public void fly()
	{
		System.out.println("it is an flying car");
	}
	public void drive()
	{
      System.out.println("it is an Driving  car");
	}

}
class AbstractionJava 
{
	public static void main(String[] args) 
	{
		car c=new wargon();
		c.fly();
		c.drive();
		c.car();

	}
}
