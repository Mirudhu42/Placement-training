package array;

public class secondlargest {
	public static void main(String[] args) {
		int arr[]= {10,50,20,80,30};
		int max=0;
		int second=0;
		for(int i=0;i<arr.length;i++) {
			if(max<arr[i]) {
				second=max;
				max=arr[i];
			}
			else if(arr[i]>second){
				second=arr[i];
			}
		}
		System.out.print("Second Largest Element:"+ second);
	}

}
