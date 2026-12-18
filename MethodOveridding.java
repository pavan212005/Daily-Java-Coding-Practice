class Calc
{
	public int add(int n1,int n2)
	{
		return n1+n2;
	}
}
class AdvCalc extends Calc
{
	public int add(int n1,int n2)
	{
		return n1+n2+1;//this is method overidding
	}
}
class MethodOveridding 
{
	public static void main(String[] args) 
	{
		AdvCalc n=new AdvCalc();
		int r=n.add(10,2);
		System.out.println(r);
	}
}
