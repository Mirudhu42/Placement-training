package hello;

public class hollowrectangle {
	public static void main(String[] args) {
		int row=5;
		int cols=5;
		for(int i=1;i<=row;i++) {
			for(int j=1;j<=cols;j++) {
				if(i==1||i==row||j==1||j==cols) {
					System.out.print("*");
				}
				else {
					System.out.print(" ");
				}
				
			}
			System.out.println();	
		}
	}

}
