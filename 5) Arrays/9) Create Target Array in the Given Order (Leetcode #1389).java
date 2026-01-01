import java.util.Arrays;
import java.util.ArrayList;

public class Main
{
    
    static int[] createTargetArray(int[] nums, int[] index) {
        
         // Arraylist to store ans
        ArrayList<Integer> list = new ArrayList<>();
        
        for(int i = 0; i < nums.length; i++) {
            list.add(index[i], nums[i]); //inserting nums[i] at index[i]
        }
        
        int[] target = new int[list.size()];  //creating new arr of size list
        
        for(int i = 0; i < target.length; i++) {
            target[i] = list.get(i);  //adding list in arr
        }
        return target;
    }
    
	public static void main(String[] args) {
	    int[] nums = {0,1,2,3,4};
	    int[] index = {0,1,2,2,1};
	    
		System.out.println(Arrays.toString(createTargetArray(nums, index)));
	}
}