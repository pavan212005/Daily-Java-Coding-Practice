package array;

public class MaxProductThreeValues {
	public static void main(String[] args) {
		int a[]= {2,7,1,      3,4};
		
		
		
		int min=Integer.MIN_VALUE;
		for (int i = 0; i < a.length-2; i++) {
			for (int j = i+1; j < a.length-1; j++) {
				for (int k = j+1;  k< a.length; k++) {
					int prod=a[i]*a[j]*a[k];
					if(prod>min)
					{
						min=prod;
					}
					
				}
			}
			
			
		}
		System.out.println(min);
	}

}
