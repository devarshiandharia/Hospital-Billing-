
public class GeneralWard extends Patient{

	private double chargePerday = 1000;
	
	public GeneralWard(int id, String name, int days, double baseCharge) {
		super(id, name, days, baseCharge);
		// TODO Auto-generated constructor stub
	}
	public double calculateBill()
	{
		return days * chargePerday;
	}
	public void display()
	{
		super.display();
		System.out.println("Ward Type : GeneralWard");
		System.out.println("Total Bill:" + calculateBill());
	}
}
