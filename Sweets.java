package lambdaInterface;

public class Sweets {
	String name;
	double cost;
	 String color;
	public Sweets(String name, double cost, String color) {
		super();
		this.name = name;
		this.cost = cost;
		this.color = color;
	}
	@Override
	public String toString() {
		return "Sweets [name=" + name + ", cost=" + cost + ", color=" + color + "]";
	}
	

}
