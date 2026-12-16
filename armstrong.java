package digitextractionprograms;

public class armstrong {
	public static void main(String[] args) {
		int n=153;
		int temp=n;
		int sum=0;
		while(n>0) {
			int digit =n%10; //digit=3
			sum = sum+digit*digit*digit; //27
			n=n/10;
		}
		if(temp==sum) {
			System.out.println("Armstrong");
		}
		else {
			System.out.println("Not Armstrong");
		}
	}

}
