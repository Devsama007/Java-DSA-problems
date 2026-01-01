import java.util.Scanner;

public class Main
{
    //Formula method
    public static double area1(double b, double h) {
        return 0.5 * b * h;
    }
    
    //Herons Formula method
    public static double area2(double side1, double side2, double side3) {
        double S = (side1 + side2 + side3) / 2;
        
        return Math.sqrt(S * (S - side1) * (S - side2) * (S - side3));
    }
    
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    
		System.out.print("Enter the Method: "); //(Formula, Herons Formula)
		String method = sc.nextLine();
		
		//Formula method
		if(method.equals("Formula")) {
		    System.out.print("Enter the base: ");
		    double b = sc.nextDouble();
		    
		    System.out.print("Enter the height: ");
		    double h = sc.nextDouble();
		    
		    System.out.print("Area of Triangle: " + area1(b, h));
		}
		
		//Herons Formula method
		if(method.equals("Herons Formula")) {
		    System.out.print("Enter side 1: ");
		    double side1 = sc.nextDouble();
		    
		    System.out.print("Enter side 2: ");
		    double side2 = sc.nextDouble();
		    
		    System.out.print("Enter side 3: ");
		    double side3 = sc.nextDouble();
		    
		    System.out.print("Area of Triangle: " + area2(side1, side2, side3));
		}
	}
}