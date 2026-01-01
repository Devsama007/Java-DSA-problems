import java.util.Scanner;

public class Main
{

	public static boolean isArmstrong(int num) {
		int sum = 0;
		int digitsCnt = 0;
		int original = num;
		int temp = num;

		// Count the Digits
		while(temp != 0) {
			digitsCnt++;
			temp = temp / 10;
		}
        
        // Armstrong check
        temp = num;
		while(temp != 0) {
			int digit = temp % 10;
			sum = sum + (int)Math.pow(digit, digitsCnt);
			temp = temp / 10;
		}

		if(sum == original) {
			return true;
		}
		return false;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter the number: ");
		int num = sc.nextInt();

		if(isArmstrong(num)) {
			System.out.println(num + " is an Armstrong number.");
		} else {
			System.out.println(num + " is not an Armstrong number.");
		}

	}
}