

public class Main
{
	public static int findMin(int[] nums) {

		int start = 0;
		int end = nums.length - 1;

		int min = Integer.MAX_VALUE;

		while(start <= end) {

			int mid = start + (end - start) / 2;

			if(nums[mid] < min) {
				min = nums[mid];
			}

			if(nums[mid] < nums[end]) {
				end = mid - 1; // Go left
			} else {
				start = mid + 1;  //Go right
			}
		}
		return min;
	}

	public static void main(String[] args) {
	    
	    int[] nums = {4,5,6,7,0,1,2};
	    
		System.out.println("Minimum element in an array is: " + findMin(nums));
	}
}