import java.util.ArrayList;
import java.util.HashMap;
import java.util.Arrays;

public class Main
{

	public static int[] intersect(int[] nums1, int[] nums2) {

		// 1) Mapping first array
		HashMap<Integer, Integer> freq = new HashMap<>();

		for(int i = 0; i < nums1.length; i++) {
			int num = nums1[i];

			freq.put(num, freq.getOrDefault(num, 0) + 1);
		}

		//2) Traversing in second and cheking with first
		ArrayList<Integer> result = new ArrayList<>();

		for(int j = 0; j < nums2.length; j++) {
			int num = nums2[j];

			//If exist then add and remove one key

			if(freq.containsKey(num) && freq.get(num) > 0) {
				result.add(num);

				freq.put(num, freq.get(num) - 1);
			}
		}

		//Returning array
		int[] ans = new int[result.size()];
		for(int k = 0; k < result.size(); k++) {
			ans[k] = result.get(k);
		}
		return ans;
	}

	public static void main(String[] args) {
	    
	    int[] nums1 = {4,9,5};
	    int[] nums2 = {9,4,9,8,4};
	    
		System.out.print("Intersection is: " + Arrays.toString(intersect(nums1, nums2)));
	}
}