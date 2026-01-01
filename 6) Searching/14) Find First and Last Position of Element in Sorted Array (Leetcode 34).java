import java.util.Arrays;

public class Main
{
	static int firstBinSearch(int[] arr, int target) {
		int start = 0;
		int end = arr.length - 1;
		int lowBnd = -1;

		while (start <= end) {

			int mid = start + (end - start) / 2;

			if (arr[mid] == target) {
				lowBnd = mid;
				end = mid - 1; //Go left in case of lower bound

			} else if (arr[mid] < target) {
				start = mid + 1;
			} else {
				end = mid - 1;
			}
		}
		return lowBnd;
	}

	static int secondBinSearch(int[] arr, int target) {
		int start = 0;
		int end = arr.length - 1;
		int upBnd = -1;

		while (start <= end) {

			int mid = start + (end - start) / 2;

			if (arr[mid] == target) {
				upBnd = mid;
				start = mid + 1; //Go right in case of upper bound

			} else if (arr[mid] < target) {
				start = mid + 1;
			} else {
				end = mid - 1;
			}
		}
		return upBnd;
	}

	public static int[] searchRange(int[] nums, int target) {

		int first = firstBinSearch(nums, target);
		int last = secondBinSearch(nums, target);

        if(first == -1 && last == -1) {
            return new int[] {-1, -1};
        } else {
            return new int[] {first, last};
        }

	}

	public static void main(String[] args) {
		
		int[] nums = {5, 7, 7, 8, 8, 10};
		int target = 8;
		
		System.out.print("First and Last are: " + Arrays.toString(searchRange(nums, target)));
	}
}