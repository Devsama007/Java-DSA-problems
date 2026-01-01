import java.util. Scanner;

public class Main
{
    
    public static double tenPointer(double cgpa) {
        return cgpa * 9.5;
    }
    
    public static double fivePointer(double cgpa) {
        return cgpa * 19;
    }
    
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    
		System.out.print("Enter the Pointer Scale (5 or 10 pointer): ");
		int scale = sc.nextInt();
		
// 		10th scale
		if(scale == 10) {
		    System.out.print("Enter CGPA (10 Scale): ");
		    double cgpa = sc.nextDouble();
		    
		    System.out.println("Percentage: " + tenPointer(cgpa));
		}
		
// 		5th scale
		if(scale == 5) {
		    System.out.print("Enter CGPA (5 Scale): ");
		    double cgpa = sc.nextDouble();
		    
		    System.out.println("Percentage: " + fivePointer(cgpa));
		}
		
	}
}