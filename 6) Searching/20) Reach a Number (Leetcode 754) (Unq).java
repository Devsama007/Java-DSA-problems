

public class Main
{

	public static int reachNumber(int target) {

		int sum = 0;
		int step = 0;
		target = Math.abs(target);

		while (sum < target) {
			step++;
			sum = sum + step;
		}

		while ((sum - target) % 2 != 0) {
			step++;
			sum = sum + step;
		}
		return step;
	}

	public static void main(String[] args) {
	    
	    int target = 7;
	    
		System.out.println("Total steps are: " + reachNumber(target));
	}
}