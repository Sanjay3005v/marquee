package capgemin_training;

import java.util.Scanner;

public class SecondMax {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter the size: ");
		int size = scan.nextInt();
		int[] nums = new int[size];
		System.out.println("Enter the array:");
		for(int i=0;i<size;i++) {
			nums[i]=scan.nextInt();
		}
		scan.close();
		System.out.println(secmax(nums));
	}
	public static int secmax(int[] nums) {
		int max1 = nums[0];
		int max2 = Integer.MIN_VALUE;
		for(int num:nums) {
			if(num>max1) {
				max2=max1;
				max1=num;
			}
			if(num<max1 && num>max2) {
				max2=num;
			}
		}
		return max2;
	}
}
