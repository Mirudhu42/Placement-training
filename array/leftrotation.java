package array;

public class leftrotation {
	public static void main(String[] args) {
		int arr[]= {1,2,3,4,5};
		int n=arr.length;
		int k=2;
		for(int r=1; r<=k; r++) {//rotation loop
			int first = arr[0];
			for(int i=0;i<n-1;i++) {//shift element to left
				arr[i]=arr[i+1];
			}
			arr[n-1]=first;//place elements at last
		}
		System.out.print("After rotation:");
		for(int i=0;i<n;i++) {
			System.out.print(arr[i]+" ");
		}
	}

}
