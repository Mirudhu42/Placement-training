package method;

public class ParameterPassing {
	static void inc(int x) {
		x++;
		System.out.println(x);
	}
	public static void main(String[] args) {
		/*int a=10;
		change(a);
		System.out.println(a);
		System.out.println(100);*/
		int a=10,b=15;
		inc(a);//Print x value by incrementing 1
		System.out.println(a); //Print a value
	}

}
