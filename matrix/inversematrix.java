package matrix;

public class inversematrix {
	public static void main(String[] args) {
		double a=1,b=2;
		double c=3,d=4;
		double determinant =(a*d)-(b*c);
		if(determinant==0) {
			System.out.println("Inverse does not exist");
		}
		else {
			System.out.println("Inverse Matrix");
			System.out.println((d/determinant)+" "+(-b/determinant));
			System.out.println((-c/determinant)+" "+(a/determinant));
			
		}
	}
}
