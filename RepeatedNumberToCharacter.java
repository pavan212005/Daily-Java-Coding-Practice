package string;

public class RepeatedNumberToCharacter{
	public static void main(String[]args)
	{
		String s="a4b1c3d2";
		String d="";
		for(int i=0;i<s.length();i++)
		{
			char ch=s.charAt(i);
			
			if(!d.contains(ch+""))
			{
				int c=s.charAt(i+1)-0;
				
				for(int j=i+1;j<s.length();j++)
				{
					d+=c;
				}
			
				
				
			}
			
			
			System.out.print(d);	
			
		}
		
	}
	

}
