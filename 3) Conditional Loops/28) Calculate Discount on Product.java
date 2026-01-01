import java.util.Scanner;

public class Main
{
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    
		System.out.print("Enter Product price: ");
		double price = sc.nextDouble();
		
		System.out.print("Enter discount percentage: ");
		double percent = sc.nextDouble();
		
		double discount = price * (percent / 100.0);
		double finalPrice = price - discount;
		
		System.out.println("Discount Amount: " + discount);
		System.out.println("Final Price after Discount: " + finalPrice);
	}
}