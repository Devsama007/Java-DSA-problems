import java.util.Scanner;

public class Main
{

	public static boolean isPerfectSquare(int num) {

		if(num == 1) {
			return true;
		}

		long start = 1;
		long end = num;

		while(start <= end) {
			long mid = start + (end - start) / 2;

			if(mid * mid == num) {
				return true;
			} else if(mid * mid < num) {
				start = mid + 1;
			} else {
				end = mid - 1;
			}
		}
		return false;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Enter the number: ");
		int num = sc.nextInt();

		System.out.print(isPerfectSquare(num));
	}
}