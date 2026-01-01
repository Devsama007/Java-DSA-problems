import java.util.Scanner;

public class Main
{

	public static int sumOfDigit(int n) {
		int sum = 0;

		while(n > 0) {
			int digit = n % 10;  // Gets the last digit
			sum = sum + digit;  // Adds it to sum
			n = n / 10;   // Removes the last digit
		}
		return sum;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter a no: ");
		int n = sc.nextInt();

		System.out.println("Sum of Digits are: " + sumOfDigit(n));
	}
}