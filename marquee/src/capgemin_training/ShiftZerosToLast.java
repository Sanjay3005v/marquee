package capgemin_training;
import java.util.Arrays;
import java.util.Scanner;
public class ShiftZerosToLast {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter size:");
		int size = scan.nextInt();
		int[] nums = new int[size];
		System.out.println("Enter the array");
		for(int i=0;i<size;i++) {
			nums[i]= scan.nextInt();
		}
		scan.close();
		Shift(nums);
	}
	public static void Shift(int[] nums) {
		int[] temp = new int[nums.length];
		int i=0;
		for(int num:nums) {
			if(num!=0) {
				temp[i++]=num;
			}
		}
		System.out.println(Arrays.toString(temp));
	}
}
	