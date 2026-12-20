package matrix;

public class InterchangeRowsColumns {
	public static void main(String[] args) {

        int a[][] = {{1, 2}, {3, 4}};

        // Interchange rows
        for(int j = 0; j < 2; j++) {
            int temp = a[0][j];
            a[0][j] = a[1][j];
            a[1][j] = temp;
        }

        // Interchange columns
        for(int i = 0; i < 2; i++) {
            int temp = a[i][0];
            a[i][0] = a[i][1];
            a[i][1] = temp;
        }

        System.out.println("After Interchanging:");

        for(int i = 0; i < 2; i++) {
            for(int j = 0; j < 2; j++) {
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }
    }

}
