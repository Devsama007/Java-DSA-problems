import java.util.ArrayList;
import java.util.Arrays;

public class Main
{
    
    static int maxEle(int[] arr) {
        int max = Integer.MIN_VALUE;
        
        for(int i = 0; i < arr.length; i++) {
            if(arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }
    
    static ArrayList<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        
        ArrayList<Boolean> result = new ArrayList<>();
        
        int maxCan = maxEle(candies);
        
        for(int i = 0; i < candies.length; i++) {
            if(candies[i] + extraCandies >= maxCan) {
                result.add(true);
            } else {
                result.add(false);
            }
        }
        return result;
    }
    
	public static void main(String[] args) {
	    
	    int[] candies = {2,3,5,1,3};
	    int extraCandies = 3; 
	    
		System.out.println(kidsWithCandies(candies, extraCandies));
	}
}