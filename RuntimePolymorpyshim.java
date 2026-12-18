//runtime polymorphism is used as an metod overidding and also method dispatch method


class Drawing
{
	public void drawing(){
		System.out.println("drawing");
	}
}
class painting extends Drawing
{
	public void drawing(){
		System.out.println("using painting");
	}
}
class brushpainting extends Drawing
{
	public void drawing(){
		System.out.println("using brush painting");
	}
}

class RuntimePolymorpyshim 
{
	public static void main(String[] args) 
	{
		Drawing d;
		d=new painting();
		d.drawing();
		d=new brushpainting();
		d.drawing();
	}
}
