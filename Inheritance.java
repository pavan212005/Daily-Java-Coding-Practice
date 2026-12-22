class Calc
{
	public int add(int n1,int n2)
	{
		return n1+n2;
	}
	public int sub(int n1,int n2)
	{
		return n1-n2;
	}
}
class AdvCalc extends Calc
{
	public int mul(int n1,int n2){
		return n1*n2;
	}
	public int div(int n1,int n2){
		return n1/n2;
	}

}
class VeryAdvCalc extends AdvCalc
{
	public  double power(int n1,int n2)
	{
		return Math.pow(n1,n2);
	}
}

class Inheritance 
{
	public static void main(String[] args) 
	{
		VeryAdvCalc obj=new VeryAdvCalc();
		int r1=obj.add(10,2);
		int r2=obj.sub(10,2);
		int r3=obj.mul(10,2);
		int r4=obj.div(10,2);
		double r5=obj.power(2,4);
		System.out.println("add"+r1+"\n"+"sub"+r2+"\n"+"mul"+r3+"\n"+"div"+r4+"\n"+"power"+r5);
	}
}
