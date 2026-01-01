import java.util.Scanner;

public class Main
{
    
    static int calDays(int day) {
        int count = 0;
        for(int i = 1; i <= day; i++) {
            if(i % 2 == 0) {
                count++;
            }
        }
        return count;
    }
    
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the Month: ");
		int month = sc.nextInt();
		int day;

		switch(month) {
		case 1:
			day = 31;
			break;

		case 2:
			day = 28;
			break;

		case 3:
			day = 31;
			break;

		case 4:
			day = 30;
			break;

		case 5:
			day = 31;
			break;

		case 6:
			day = 30;
			break;

		case 7:
			day = 31;
			break;

		case 8:
			day = 31;
			break;

		case 9:
			day = 30;
			break;

		case 10:
			day = 31;
			break;

		case 11:
			day = 30;
			break;

		case 12:
			day = 31;
			break;

		default:
			day = -1;
		}
		System.out.println("Kunal can go out on " + calDays(day) + " days in Month " + month);
	}
}