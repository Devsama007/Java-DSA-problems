import java.util.HashSet;
import java.util.Arrays;

public class Main
{

	public static int[] fairCandySwap(int[] aliceSizes, int[] bobSizes) {

		int sumA = 0;
		for (int i = 0; i < aliceSizes.length; i++) {
			sumA = sumA + aliceSizes[i];
		}

		int sumB = 0;
		for (int j = 0; j < bobSizes.length; j++) {
			sumB = sumB + bobSizes[j];
		}

		int target = (sumA - sumB) / 2;

		HashSet<Integer> set = new HashSet<>();

		for (int i = 0; i < aliceSizes.length; i++) {
			set.add(aliceSizes[i]);
		}

		for (int b = 0; b < bobSizes.length; b++) {
			int a = bobSizes[b] + target;

			if (set.contains(a)) {
				return new int[] {a, bobSizes[b] };
			}
		}
		return new int[0];

	}

	public static void main(String[] args) {
	    
	    int[] aliceSizes = {1, 1};
	    int[] bobSizes = {2, 2};
	    
		System.out.print("Fair Candy Swap: " + Arrays.toString(fairCandySwap(aliceSizes, bobSizes)));
	}
}