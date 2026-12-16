class adjacentPairs 
{
	public static void main(String[] args) 
	{
		int a[]={2,3,4,5,0,1,4,1};
		int ele=5;
		for (int i=0;i<=a.length-1;i++)
		{
			if(a[i]+a[i+1]==ele)
			{
				System.out.println(a[i]+","+a[i+1]);
				i++;
			}
		}

	}
}
