/* wap to find this sum of the number present in the range of m to n*/
import java.util.Scanner;
class GivenRangeMtoN
{
	public static void main(String[] args) 
	{
		Scanner s=new Scanner(System.in);
		System.out.println("Enter a M value");
		int m= s.nextInt();
		System.out.println("Enter a N value");
		int n=s.nextInt();
		 int sum=0;
		System.out.println("total sum numbers from "+m+ "to"+n);
		for( int i=m;i<=n;i++)
		{
			sum=sum+i;//sum adddition to looping variable
		}
		System.out.println(sum);

	}
}
