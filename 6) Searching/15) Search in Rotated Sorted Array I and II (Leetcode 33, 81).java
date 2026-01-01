

public class Main
{

	public static boolean search(int[] nums, int target) {

		int start = 0;
		int end = nums.length - 1;

		while (start <= end) {

			int mid = start + (end - start) / 2;

			if (nums[mid] == target) {
				return true;
			}

			//Corner case in case of Duplicate, if finded mid is equal to start and mid
			if(nums[start] == nums[mid] && nums[end] == nums[mid]) {
				start++;
				end--;
				continue;
			}

			//====== Left Part ======
			if (nums[start] <= nums[mid]) {

				// In left part a target always should be >= start and < mid
				if (target >= nums[start] && target < nums[mid]) {
					end = mid - 1; // Go left

				} else { // If target > mid
					start = mid + 1; // Go right
				}

			} else {
				//====== Right Part ======

				// In right part a target always should be <= end and > mid
				if (target <= nums[end] && target > nums[mid]) {
					start = mid + 1; //Go right

				} else { //If target < mid
					end = mid - 1; //Go left
				}
			}
		}
		return false;
	}

	public static void main(String[] args) {
	    
		int[] nums1 = {2,5,6,0,0,1,2};
		int target1 = 0;
		
		System.out.println("Target Exists?: " + search(nums1, target1));
		
		int[] nums2 = {4, 5, 6, 7, 0, 1, 2};
		int target2 = 0;
		
		System.out.println("Target Exists?: " + search(nums2, target2));
	}
}