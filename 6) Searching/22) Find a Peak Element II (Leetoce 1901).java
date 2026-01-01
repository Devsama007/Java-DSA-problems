import java.util.Arrays;

public class Main
{

	public static int[] findPeakGrid(int[][] mat) {

		int rows = mat.length;
		int cols = mat[0].length;
		int[] peak = new int[] {0, 0};

		//start and end for bin search
		int start = 0;
		int end = cols - 1;

		while(start <= end) {
			int mid = start + (end - start) / 2;

			//find row index of max element in mid col
			int maxRow = 0;

			for(int r = 0; r < rows; r++) {
				if(mat[r][mid] > mat[maxRow][mid]) {
					maxRow = r;
				}
			}

			int left = mid > 0 ? mat[maxRow][mid - 1] : -1;

			int right = mid < cols - 1 ? mat[maxRow][mid + 1] : -1;

			if(mat[maxRow][mid] > left && mat[maxRow][mid] > right) {

				peak[0] = maxRow;
				peak[1] = mid;

				return peak;
			}

			else if(right > mat[maxRow][mid]) {
				start = mid + 1;

			} else {
				end = mid - 1;

			}
		}
		return peak;
	}

	public static void main(String[] args) {
		
		int[][] mat = {
		    {10,20,15},
		    {21,30,14},
		    {7,16,32}
		};
		
		System.out.println("Peak at index: " + Arrays.toString(findPeakGrid(mat)));
	}
}