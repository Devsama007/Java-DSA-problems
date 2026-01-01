import java.util.Scanner;

public class Main
{
	public static int peakIndexInMountainArray(int[] arr) {

		int start = 0;
		int end = arr.length - 1;

		while(start < end) {
			int mid = start + (end - start) / 2;

			//Comparing mid with its next element

			if(arr[mid] > arr[mid + 1]) {
				//Descending part, mid might be the peak so keep it
				end = mid;

			} else {
				//Ascending part
				start = mid + 1;
			}
		}
		return start;
	}

	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    
		//int[] arr = {0,10,5,2};
		
		System.out.print("Enter n: ");
		int n = sc.nextInt();
		
		int arr[] = new int[n];
		
		System.out.print("Enter array: ");
		for(int i = 0; i < n; i++) {
		    arr[i] = sc.nextInt();
		}
		
		System.out.print("Peak at Index: " + peakIndexInMountainArray(arr));
	}
}