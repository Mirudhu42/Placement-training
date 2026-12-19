package array;

public class thirdlargest {
	public static void main(String[] args) {
		int arr[] = {10,50,20,80,30};
		int max=0;
		int second=0;
		int third=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>max) {
				third=second;
				second=max;
				max=arr[i];
			}
			else if(arr[i]>third) {
				third=arr[i];
			}
		}
		System.out.print("The third largest element: "+ third);
	}
}
