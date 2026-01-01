import java.util.Scanner;
import java.util.ArrayList;

public class Main
{
	// Taking user input
	static ArrayList<Integer> getNumbers()  {
		Scanner sc = new Scanner(System.in);

		ArrayList<Integer> numbers = new ArrayList<>();

		System.out.println("Enter numbers (Enter 0 to exit):");
		while(true) {
			int num = sc.nextInt();

			if(num == 0) {
				break;
			}
			numbers.add(num);
		}
		return numbers;
	}

	// Summing negative nos.
	static int sumNegative(ArrayList<Integer>list) {
		int sum = 0;

		for(int num : list) {
			if(num < 0) {
				sum = sum + num;
			}
		}
		return sum;
	}

	// Summing odd and even
	static int sumOdd(ArrayList<Integer>list) {
		int sum = 0;

		for(int num : list) {
			if(num % 2 != 0 && num > 0) {
				sum = sum + num;
			}
		}
		return sum;
	}

	static int sumEven(ArrayList<Integer>list) {
		int sum = 0;

		for(int num : list) {
			if(num % 2 == 0 && num > 0) {
				sum = sum + num;
			}
		}
		return sum;
	}

	public static void main(String[] args) {
		ArrayList<Integer> numbers = getNumbers();

		System.out.println("List is: " + numbers);

		int negResult = sumNegative(numbers);
		System.out.println("Negative sum is: " + negResult);

		int oddResult = sumOdd(numbers);
		System.out.println("Odd sum is: " + oddResult);

		int evenResult = sumEven(numbers);
		System.out.println("Even sum is: " + evenResult);
	}
}