class NeonNumber 
{
	public static void main(String[] args) 
	{
		int n=9;
		int temp=n*n;
		int sum=0;
		while(temp>0)
		{
			int ld=temp%10;
			sum+=ld;
			temp/=0;

		}
		if(sum==temp)
			System.out.println("it is an neon number");		
	}
}
