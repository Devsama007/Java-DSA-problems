import java.util.*;

class VersionControl {
    // simulate the hidden API
    protected static int badVersion;

    protected boolean isBadVersion(int version) {
        return version >= badVersion;
    }
}

public class Main extends VersionControl {

    public int firstBadVersion(int n) {
        int start = 1;
        int end = n;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (isBadVersion(mid)) {
                // mid might be the first bad, so search left
                end = mid - 1;
            } else {
                // mid is good, so search right
                start = mid + 1;
            }
        }

        return start; // start will land on the first bad version
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter total versions (n): ");
        int n = sc.nextInt();

        System.out.print("Enter the first bad version: ");
        badVersion = sc.nextInt();

        Main sol = new Main();
        System.out.println("First bad version is: " + sol.firstBadVersion(n));
    }
}
