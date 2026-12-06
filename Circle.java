package methodParameter;

public class Circle {
	public static double pi=3.14;
	
	public double area(int r)
	{
		return pi*r*r;
	}
	public double circumFerence(int r)
	{
		return 2*pi*r;
	}
	public double diameter( int r)
	{
		return 2*r;
	}
	public static void main (String []args)
	{
		Circle area =new Circle();
		double findArea=area.area(2);
		System.out.println("area of circle :" +findArea);
		Circle circum =new Circle();
		double findCircum=circum.circumFerence(3);
		System.out.println(" circumference :" +findCircum);
		Circle diameter =new Circle();
		double findDiameter=diameter.diameter(4);
		System.out.println(" diameter :" +findDiameter);
		Circle area1 =new Circle();
		double findArea1=area1.area(5);
		System.out.println("area of circle :" +findArea1);
		Circle circum1 =new Circle();
		double findCircum1=circum1.circumFerence(10);
		System.out.println(" circumference :" +findCircum1);
		Circle diameter1 =new Circle();
		double findDiameter1=diameter1.diameter(8);
		System.out.println(" diameter :" +findDiameter1);
		
		
	}
	

}
