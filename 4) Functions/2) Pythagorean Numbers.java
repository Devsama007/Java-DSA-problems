import java.util.Scanner;

public class Main
{

	static boolean isPythagorean(int n1, int n2, int n3) {
		if((n1 * n1) + (n2 * n2) == (n3 * n3) ||
		        (n1 * n1) + (n3 * n3) == (n2 * n2) ||
		        (n2 * n2) + (n3 * n3) == (n1 * n1)
		  ) {
			return true;
		}
		return false;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter 3 numbers: ");

		int n1 = sc.nextInt();
		int n2 = sc.nextInt();
		int n3 = sc.nextInt();

		if(isPythagorean(n1, n2, n3) == true) {
			System.out.println("Given numbers " + n1 + ", " + n2 + ", " + n3 + " are Pythagorean numbers");
		} else {
			System.out.println("Given numbers " + n1 + ", " + n2 + ", " + n3 + " are not Pythagorean numbers");
		}
	}
}