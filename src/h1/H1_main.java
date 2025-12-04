package h1;

public class H1_main {
	public static void main(String[] args) {	
		
	Zahl z;
	z = new Zahl();
		
	z.num = 2;
		
	z.setEven();
	z.setPositive();
	z.setSmall();
	
	
	
System.out.println("num ist: " + z.num);
System.out.println("even ist: " + z.even);
System.out.println("positive ist: " + z.positive);
System.out.println("small ist: " + z.small);
	
	}
}