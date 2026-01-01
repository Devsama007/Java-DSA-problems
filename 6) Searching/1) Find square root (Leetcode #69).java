//sqr root of number
import java.util.Scanner;

public class Main
{
	public static int mySqrt(int x) {

		if(x == 0 || x == 1)
			return x;

		int left = 1;
		int right = x/2;
		int ans = 0;

		while(left <= right) {

			int mid = left + (right - left) / 2;

			long sqr = (long) mid * mid;

			if(sqr == x) {
				return mid;

			} else if(sqr < x) {
				left = mid + 1;  //too snall move right
				ans = mid;   //storing ans in case of overflow

			} else {
				right = mid - 1;   //too big move left
			}
		}
		return ans;
	}


	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter the number: ");
		int x = sc.nextInt();

		System.out.println("Sqr root of " + x + " is: " + mySqrt(x));
	}
}