package matrix;

public class inversematrix {
	public static void main(String[] args) {

        int a[][] = {{1, 2}, {3, 4}};

        int det = a[0][0] * a[1][1] -
                  a[0][1] * a[1][0];

        if(det == 0) {
            System.out.println("Inverse does not exist");
        }
        else {
            System.out.println("Inverse Matrix:");

            System.out.printf("%.2f %.2f%n",
                (double)a[1][1]/det,
                (double)-a[0][1]/det);

            System.out.printf("%.2f %.2f%n",
                (double)-a[1][0]/det,
                (double)a[0][0]/det);
        }
    }
}
