
public class Patient {
	protected int id;
	protected String name;
	protected int days;
	protected double baseCharge;
	
	public Patient(int id,String name,int days,double baseCharge)
	{
		this.id = id;
		this.name = name;
		this.days = days;
		this.baseCharge = baseCharge;
	}
	public double calculateBill()
	{
		return baseCharge * days;
	}
	public void display()
	{
		System.out.println("Patient Id:" + id);
		System.out.println("Name:" + name);
		System.out.println("Days:" + days);
	}
}
