

public class Main
{

	public static int singleNonDuplicate(int[] nums) {
		if (nums.length == 1)
			return nums[0];
		int start = 0;
		int end = nums.length - 1;

		while (start < end) {
			int mid = start + (end - start) / 2; // divide the array

			if (nums[mid] == nums[mid + 1]) {
				mid = mid - 1; //two same elements should be in same half
			}

			if ((mid - start + 1) % 2 != 0) {
				end = mid; // checking the length of left half.
				//If its is odd then update ur right pointer to mid
			}

			else {
				start = mid + 1; // else your right half will be odd then update your left pointer to mid+1
			}
		}

		return nums[start]; //left pointer will have the answer at last
	}

	public static void main(String[] args) {
	    
	    int[] nums = {1,1,2,3,3,4,4,8,8};
	    
		System.out.print("Single non duplcate element is: " + singleNonDuplicate(nums));
	}
}