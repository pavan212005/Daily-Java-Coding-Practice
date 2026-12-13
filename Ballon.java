package style2programming;

public class Ballon {
	public static   String gasType="helium";
	public String balloncolor;
	public String ballonshape;
	public int ballonprice;
	public void ballonDetails(String color,String shape,int price)
	{
		balloncolor=color;
		ballonshape=shape;
		ballonprice=price;
	}
	public void displayBallonDetails()
	{
		System.out.println("gas inside ballon is :" +gasType);
		System.out.println("ballon color :" +balloncolor);
		System.out.println("gas inside ballon is :" +ballonshape);
		System.out.println("gas inside ballon is :" +ballonprice);
		System.out.println("......................................");
	}
	public static void main( String[]args) {
		Ballon b1=new Ballon();
		Ballon b2=new Ballon();
		b1.ballonDetails( "blue", "diamond", 20);
		b1.displayBallonDetails();
		b2.ballonDetails( "green", "diamond", 50);
		b2.displayBallonDetails();
		
	}

}
