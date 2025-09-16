package capgemin_training;

import java.util.*;

public class LeftShiftArrayKTimes {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter the size of the Array: ");
		int size = scan.nextInt();
		int[] arr = new int[size];
		System.out.println("Enter the elements: ");
		for (int i = 0; i < arr.length; i++) {
			arr[i] = scan.nextInt();
		}
		System.out.println("Enter the number of times to shift: ");
		int n = scan.nextInt();
		scan.close();
		rotate(arr, n);
		System.out.println(Arrays.toString(arr));
	}
	
	//Using left shift n times
	public static void shift(int[] arr, int n) {

		int len = arr.length;
		int temp = arr[0];
		for (int j = 0; j < n; j++) {
			for (int i = 0; i < len - 1; i++) {
				arr[i] = arr[i + 1];
			}
		}
		arr[len - 1] = temp;
	}
	
	//reversing the array to get the final array after shifting 
	public static void rotate(int[] nums, int k) {
		int n = nums.length;
		k %= n;
		reverse(nums, 0, n - 1);
		reverse(nums, 0, k - 1);
		reverse(nums, k, n - 1);
	}

	public static void reverse(int[] nums, int i, int j) {
		while (i < j) {
			int temp = nums[i];
			nums[i] = nums[j];
			nums[j] = temp;
			i++;
			j--;
		}
	}
}
