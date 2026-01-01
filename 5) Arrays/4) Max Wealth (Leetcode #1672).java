

public class Main
{
    
    public static int maxWealth(int[][] arr) {
        
        int ans = 0;
        
        for(int i = 0; i < arr.length; i++) {
            int sum = 0;
            
            for(int j = 0; j < arr[i].length; j++) {
                
                sum = sum + arr[i][j];
            }
            ans = Math.max(ans, sum);
        }
        return ans;
    }
    
	public static void main(String[] args) {
	    
	    int[][] accounts = {
	        {1, 2, 3},
	        {3, 2, 1},
	        {10, 0, 1}
	    };
	    
		System.out.println("Max Wealth is: " + maxWealth(accounts));
	}
}