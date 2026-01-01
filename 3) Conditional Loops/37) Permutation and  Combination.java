import java.util.Scanner;

public class Main
{
	// Calculating Factorial
	static int factNo(int n) {

		int mul = 1;

		for(int i = n; i > 0; i--) {
			mul = mul * i;
		}
		return mul;
	}

	// Permutation
	static int calPermutation(int n, int r)  {
		return factNo(n) / factNo(n - r);
	}
    
    // Combination
	static int calCombination(int n, int r) {
		return factNo(n) / (factNo(n - r) * factNo(r));
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter n: ");
		int n = sc.nextInt();

		System.out.print("Enter r: ");
		int r = sc.nextInt();


		if(n < 0 || r < 0 || r > n) {
			System.out.println("Invalid input. Ensure n >= r >= 0.");
		} else {
			System.out.println("Permutation of " + n + "P" + r + " is: " + calPermutation(n, r));

			System.out.println("Combination of " + n + "C" + r + " is: " + calCombination(n, r));
		}
	}
}