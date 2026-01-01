import java.util.HashSet;
import java.util.Arrays;

public class Main
{

	public static int[] intersection(int[] nums1, int[] nums2) {

		HashSet<Integer> set = new HashSet<>();
		HashSet<Integer> result = new HashSet<>();

		for(int i = 0; i < nums1.length; i++) {
			set.add(nums1[i]);
		}

		for(int j = 0; j < nums2.length; j++) {
			if(set.contains(nums2[j])) {
				result.add(nums2[j]);
			}
		}

		//Converting arraylist in array
		int[] ans = new int[result.size()];
		int k = 0;

		for(int num : result) {
			ans[k++] = num;
		}
		return ans;
	}

	public static void main(String[] args) {
	    
	    int[] nums1 = {4,9,5};
	    int[] nums2 = {9,4,9,8,4};
	    
		System.out.println("Intersection is: " + Arrays.toString(intersection(nums1, nums2)));
	}
}