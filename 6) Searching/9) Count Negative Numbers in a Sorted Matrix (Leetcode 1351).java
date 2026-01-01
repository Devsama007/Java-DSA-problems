

public class Main
{

	public static int countNegatives(int[][] grid) {

		int row = 0;
		int col = grid[0].length - 1;
		int n = grid.length;
		int count = 0;

		while(row < grid.length && col >= 0) {

			if(grid[row][col] >= 0) {
				row++;                 //go down
			} else {
				count = count + (n - row);
				col--;                 //go left
			}
		}
		return count;
	}

	public static void main(String[] args) {
	    
	    int[][] arr = {{4,3,2,-1},
	                   {3,2,1,-1},
	                   {1,1,-1,-2},
	                   {-1,-1,-2,-3}};
	                   
		System.out.print("Negative count is: " + countNegatives(arr));
	}
}