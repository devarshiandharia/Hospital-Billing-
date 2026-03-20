
public class ICU extends Patient {

	private double chargePerday = 5000;
	
	public ICU(int id, String name, int days, double baseCharge) {
		super(id, name, days, baseCharge);
		// TODO Auto-generated constructor stub
	}
	public double calculateBill()
	{
		double base = days * chargePerday;
		double tax = base * 0.12;
		return base + tax;
	}
	public void display()
	{
		super.display();
		System.out.println("Ward Type : ICU");
		System.out.println("Total Bill:" + calculateBill());
	}

}
