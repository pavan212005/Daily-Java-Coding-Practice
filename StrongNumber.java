import java.util.Scanner;
class StrongNumber 
{
	public static boolean isStrong(int num)
	{
		int temp=num;
		int sum =0;
		while(num>0){
			int ld=num%10;
		 sum+=Factroial(ld);
			
			num/=10;
		}
		if(sum==temp) return true;
		else
			return false;
	}


public static int Factroial(int num)
	{
	 int fact=1;
	 for (int i=1;i<=num;i++)
	 {
		 fact*=i;
	 }
	 return fact;
 }

	public static void main(String[] args) 
	{
	System.out.println("Enter a number");
	 Scanner s=new Scanner(System.in);
	 int num=s.nextInt();
	if(isStrong (num))  System.out.println("it is sroeng number") ;


	}
}
