import java.util.Scanner;

public class Main
{
    //Diagonal Method
    public static double area1(double d1, double d2)  {
        return (d1 * d2) / 2;
    }
    
    //Base Height Method
    public static double area2(double b, double h) {
        return b * h;
    }
    
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    
		System.out.print("Enter the Method (Diagonal or Base Height): ");
		
		String method = sc.nextLine();
		
		//Diagonal Method
		if(method.equals("Diagonal")) {
		    System.out.print("Enter Diagonal 1: ");
		    double d1 = sc.nextDouble();
		    
		    System.out.print("Enter Diagonal 2: ");
		    double d2 = sc.nextDouble();
		    
		    System.out.print("Area of Rhombus is: " + area1(d1, d2) + " sq.units");
		}
		
		//Base Height Method
		if(method.equals("Base Height")) {
		    System.out.print("Enter base: ");
		    double b = sc.nextDouble();
		    
		    System.out.print("Enter height: ");
		    double h = sc.nextDouble();
		    
		    System.out.print("Area of Rhombus is: " + area2(b, h) + " sq.units");
		}
	}
}