package capgemin_training;
import java.util.*;
import java.util.Map.Entry;
public class freq {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter the size");
		int size = scan.nextInt();
		int[] nums = new int[size];
		System.out.println("Enter the elements");
		for(int i=0;i<size;i++) {
			nums[i]=scan.nextInt();
		}
		scan.close();
		frequency(nums);
	}
//Using map
//	public static void frequency(int[] nums) {
//		Map<Integer,Integer> map = new HashMap<>();
//		int maxfreq=Integer.MIN_VALUE;
//		int minfreq=Integer.MAX_VALUE;
//		for(int num:nums) {
//			map.put(num,map.getOrDefault(num,0)+1);
//		}
//		for( Entry<Integer, Integer> num:map.entrySet()) {
//			if(num.getValue()>maxfreq) {
//				maxfreq=num.getValue();
//			}
//			if(num.getValue()<minfreq) {
//				minfreq=num.getValue();
//			}
//		}
//		
//		System.out.println(map.toString());
//		
//		System.out.print("Minimum frequency element : ");
//		for(Entry<Integer,Integer> num:map.entrySet()) {
//			if(num.getValue()==maxfreq) {
//				System.out.print(num.getValue()+" ");
//			}
//		}
//		System.out.println();
//		
//		System.out.println("Maximum frequency element : ");
//		for(Entry<Integer,Integer> num:map.entrySet()) {
//			if(num.getValue()==minfreq) {
//				System.out.print(num.getValue()+" ");
//			}
//		}
//		System.out.println();
//	}
	public static void frequency(int[] nums) {
	int[] freq = new int[101]; 
	
	int maxfreq=0;
	int minfreq=Integer.MAX_VALUE;
	
	int min=nums[0];
	int max=nums[0];
	
	for(int num:nums) {
		freq[num]++;
	}
//	System.out.println(Arrays.toString(freq));
	
	for( int i=0;i<freq.length;i++) {
		if(freq[i]>0) {
			System.out.print(i+" => "+freq[i]+" ");
			if(freq[i]>maxfreq) {
				maxfreq=freq[i];
			}
			if(freq[i]<minfreq) {
				minfreq=freq[i];
			}
		}
	}
	
	System.out.println();

	System.out.println("Maximum frequency element : ");
	for(int num:freq) {
		if(num==maxfreq) {
			System.out.print(num+" ");
		}
	}
	System.out.println();
	
	System.out.println("Minimum frequency element : ");
	for(int num:freq) {
		if(num==minfreq) {
			System.out.print(num+" ");
		}
	}
	System.out.println();
	
	}
}
