package array;

public class rightrotation {
	public static void main(String[] args) {
		int arr[]= {1,2,3,4,5};
		int n=arr.length;
		int k=2;
		for(int r=1; r<=k; r++) {
			int last = arr[n-1];
			for(int i=n-1;i>=0;i--) {
				arr[i]=arr[0];
			}
			arr[n-1]=last;
		}
		System.out.print("After rotation:");
		for(int i=0;i<n;i++) {
			System.out.print(arr[i]+" ");
		}
	}

}
