package string;

public class RepeatedCharacter {
	public static void main(String[]args)
	{
		String s="aaaabcccdd";
		String d="";
		for(int i=0;i<s.length();i++)
		{
			char ch=s.charAt(i);
			int c=1;
			if(!d.contains(ch+""))
			{
				
				for(int j=i+1;j<s.length();j++)
				{
					if(ch==s.charAt(j))
					{
						c++;
					}
				}
				d+=ch;
				System.out.print(ch+""+c);
				
			}
			
			
				
			
		}
		
	}
	

}
