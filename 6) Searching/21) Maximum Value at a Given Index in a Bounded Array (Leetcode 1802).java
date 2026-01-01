import java.util.Scanner;

public class Main
{

	//Function for sum
	static long getSumByFormula(long count, long x) {
		return (count * x) - (count * (count + 1)) / 2;
	}

	public static int maxValue(int n, int index, int maxSum) {

		//Applying binary search here

		long start = 1;
		long end = maxSum; //cant go further than max

		int result = 0; //initial result

		while(start <= end) {

			long mid = start + (end - start) / 2;


			//Now we have to take sum of left and right side of taken index

			//===========Left Side=========

			long leftCount = Math.min((long)index, mid - 1);

			long leftSum = getSumByFormula(leftCount, mid);

			leftSum = leftSum + Math.max((long)0, index - (mid - 1)) ; //Extra 1s if any


			//===========Left Side=========

			long rightCount = Math.min((long)n - index - 1, mid - 1);

			long rightSum = getSumByFormula(rightCount, mid);

			rightSum = rightSum + Math.max((long)0, n - index - 1 - (mid - 1)) ; //Extra 1s if any


			//=========Total Sum

			long totalSum = leftSum + mid + rightSum;

			if(totalSum <= maxSum) {
				result = (int)mid;  //storing result and checking further

				start = mid + 1;

			} else {
				end = mid - 1;
			}
		}
		return result;
	}

	public static void main(String[] args) {
	    
	    Scanner sc = new Scanner(System.in);
	    
	    System.out.print("Enter value of n: ");
	    int n = sc.nextInt();
	    
	    System.out.print("Enter value of index: ");
	    int index = sc.nextInt();
	    
	    System.out.print("Enter value of maxSum: ");
	    int maxSum = sc.nextInt();
	    
		System.out.println("Max Value is: " + maxValue(n, index, maxSum));
	}
}