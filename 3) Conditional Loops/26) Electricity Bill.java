import java.util.Scanner;

public class Main
{
    
    public static double calBill(double n) {
        double bill = 0;
        double fixedCharge = 50;
        
        if(n <= 100) {
            bill = n * 1.5;
        } else if(n <= 200) {
            bill = (100 * 1.5) + ((n - 100) * 2);
        } else if(n <= 300) {
            bill = (100 * 1.5) + (100 * 2) + ((n - 200) * 3);
        } else { // if > tha 300
            bill = (100 * 1.5) + (100 * 2) + (100 * 3) + ((n - 300) * 5);
        }
        return bill + fixedCharge;
    }
    
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    
		System.out.print("Enter the number of units consumed: ");
		double n = sc.nextDouble();
		
		System.out.println("Electricity Bill is: $" + calBill(n));
	}
}