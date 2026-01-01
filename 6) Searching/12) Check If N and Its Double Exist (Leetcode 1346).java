import java.util.HashSet;

public class Main
{
	public static boolean checkIfExist(int[] arr) {

		HashSet<Integer> set = new HashSet<>();

		for(int i = 0; i < arr.length; i++) {

			if(set.contains(2 * arr[i]) || (arr[i] % 2 == 0 && set.contains(arr[i] / 2))) {
				return true;
			}
			set.add(arr[i]);
		}
		return false;
	}

	public static void main(String[] args) {
	    
	    int[] arr = {10,2,5,3};
	    
		System.out.print("Check If N and Its Double Exist: " + checkIfExist(arr));
	}
}