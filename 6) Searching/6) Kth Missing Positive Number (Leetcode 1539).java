

public class Main
{

	public static int findKthPositive(int[] arr, int k) {

		int start = 0;
		int end = arr.length - 1;

		while(start <= end) {
			int mid = start + (end - start)/ 2;

			int miss = arr[mid] - (mid + 1);

			if(miss < k) {
				start = mid + 1;
			} else {
				end = mid - 1;
			}
		}
		return end + k + 1;
	}

	public static void main(String[] args) {
		
		int[] arr = {2,3,4,7,11};
		int k = 5;
		
		System.out.print("Ans is: " + findKthPositive(arr, k));
	}
}