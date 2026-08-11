package myfirstjavaproject;

public class Cricketer {
	int jersyNo;
	String criketerName;
	static int countryId=1;
	static String countryName="india";

	public static void main(String[] args) {
		System.out.println("cricketer into:");
		
		System.out.println(countryId);
		System.out.println(countryName);
		Cricketer msd= new Cricketer();
				msd.jersyNo=7;
				msd.criketerName="thala";
				System.out.println("jersy  N0 :"+msd.jersyNo);
				System.out.println("cricketer Name  :"+msd.criketerName);
				Cricketer.countryName="dff";
				
				
				
				
				
		
		

	}

}
