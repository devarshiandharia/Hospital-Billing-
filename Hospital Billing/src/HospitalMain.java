
public class HospitalMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Patient p1 [] = new Patient[5];
		
		p1[0] = new GeneralWard(1, "Rahul", 3, 0);
		p1[1] = new ICU(2, "Priya", 2, 0);
		p1[2] = new GeneralWard(3, "Amit", 4, 0);
		p1[3] = new ICU(4, "Neha", 1, 0);
		p1[4] = new GeneralWard(5, "Ravi", 5, 0);
	
		double totalIncome =0;
		
		for(int i=0; i<p1.length;i++)
		{
			System.out.println("\n Patient" + (i+1));
			p1[i].display();
			
			totalIncome = totalIncome + p1[i].calculateBill();
		}
		System.out.println("\n Total Hospital Income:" + totalIncome);
	}
	

}
