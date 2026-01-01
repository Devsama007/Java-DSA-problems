import java.util.Arrays;

public class Main
{

	public static int[] findRightInterval(int[][] intervals) {

		int n = intervals.length;

		int[][] starts = new int[n][2];

		int[] result = new int[n];

		//for building array of (start, index)

		for (int i = 0; i < n; i++) {
			starts[i][0] = intervals[i][0];

			starts[i][1] = i;
		}

		//sorting the array
		Arrays.sort(starts, (a, b) -> a[0] - b[0]);

		//Loop through each interval
		for (int i = 0; i < n; i++) {

			int end = intervals[i][1];

			//Binary search
			int l = 0;
			int h = n - 1;
			int ansIdx = -1;

			while (l <= h) {

				int mid = l + (h - l) / 2;

				if (starts[mid][0] >= end) {
					ansIdx = mid;
					h = mid - 1; //go left, there may be another index

				} else {
					l = mid + 1; //go right
				}
			}

			//Extracting original answer
			if (ansIdx != -1) {
				result[i] = starts[ansIdx][1];

			} else {
				result[i] = -1;

			}
		}
		return result;

	}

	public static void main(String[] args) {
	    
	    int[][] arr = {
	        {3, 4},
	        {2, 3},
	        {1, 2}
	    };
	    
		System.out.println("Array is: " + Arrays.toString(findRightInterval(arr)));
	}
}