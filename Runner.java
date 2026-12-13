package style2programming;

import java.io.PrintStream;

public class Runner {
	public static int participating=40;
	public String name;
	public int jerseyNumber;
	public  int avgSpeed;
	public int totalDistance ;
	private Object timeInseconds;
	private Object timeTaken;
	private int res;
	public void runnerDetails(String n,int jerno,int avg, int total)
	{
		name=n;
		jerseyNumber=jerno;
		avgSpeed=avg;
		totalDistance=total;
		
	}
	public double timeTaken()
	{
		int res=avgSpeed/totalDistance;
		return res;
	}
	public void timeInseconds()
	{
		int timeInSec=res*60*60;
		System.out.println("timetaken "+timeInSec);
	}
	public void display()
	{
		
		System.out.println("participating :-"+participating);
		System.out.println("name :-"+name);
		System.out.println("jerseyno :-"+jerseyNumber);
		System.out.println("avgspeed :-"+avgSpeed);
		System.out.println("totaldistance :-"+totalDistance);
		timeInseconds();
		
		
	
	}
	
	public static void main(String[] args) {
		Runner runner1=new Runner();
		Runner runner2=new Runner();
      runner1.runnerDetails("pavan", 17, 60, 8);
      runner1.display();
      runner2.runnerDetails("sai", 18, 70, 9);
      runner2.display();
      runner2.timeTaken();
		
		
		
		
	}
	
	
	

}
