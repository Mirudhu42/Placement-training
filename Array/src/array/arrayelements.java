package array;
import java.util.*;

public class arrayelements {
	public static void main(String[] args) {
		int [] arr= {10,20,30,40,50};
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i]);
		}
		Scanner sc = new Scanner(System.in);
		int arr1[] = new int[5];
		System.out.println("Enter 5 elements:");
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i]);
		}
		
	}

}
