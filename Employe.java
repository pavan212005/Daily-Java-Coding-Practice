package listiterators;
import java.util.ArrayList;
import java.util.Collections;

public class Employe  {
	int id;
	String name;
	double sal;
	public Employe(int id, String name, double sal) {
		super();
		this.id = id;
		this.name = name;
		this.sal = sal;
	}
	public String toString() {
		return "Employe [id=" + id + ", name=" + name + ", sal=" + sal + "]";
	}
	
  public static void main(String[] args) {
	ArrayList<Employe> emp=new ArrayList<Employe>();
	emp.add(new Employe(1,"pavan",2498125));
	emp.add(new Employe(1,"pavan",100000));
	emp.add(new Employe(1,"pavan",200000));
	emp.add(new Employe(1,"pavan",80000));
	emp.add(new Employe(1,"pavan",900000));
	emp.add(new Employe(1,"pavan",247981));
	emp.add(new Employe(1,"pavan",12000));
	emp.add(new Employe(1,"pavan",300000));
	double total=0;
	for(Employe e:emp)
	{
		total =total+e.sal;
	}
	double avg=total/emp.size();
	ArrayList<Employe>result=new ArrayList<>();
	for(Employe e:emp)
	{
		if(e.sal>avg)
		{
			result.add(e);
		}
	}
	
	
}

}
