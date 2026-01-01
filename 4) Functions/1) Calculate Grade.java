import java.util.Scanner;

public class Main
{
    
    static String calGrade(int n) {
        if(n < 0 || n > 100) {
            return "Invalid Marks";
        }
        
        if(n > 90 && n <= 100) {
            return "AA";
        } else if (n > 80 && n <= 90) {
            return "AB";
        } else if (n > 70 && n <= 80) {
            return "BB";
        } else if (n > 60 && n <= 70) {
            return "BC";
        } else if (n > 50 && n <= 60) {
            return "CD";
        } else if (n > 40 && n <= 50) {
            return "DD";
        } else {
            return "Fail";
        }
        
    }
    
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    
	    System.out.print("Enter the Marks: ");
	    int marks = sc.nextInt();
	    
		System.out.println("Your Grade is: " + calGrade(marks));
	}
}