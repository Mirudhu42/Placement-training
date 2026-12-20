package matrix;


public class AdjacencyMatrix {
    public static void main(String[] args) {

        int a[][] = {
            {0, 1, 1},
            {1, 0, 0},
            {1, 0, 0}
        };

        System.out.println("Adjacency Matrix:");

        for(int i = 0; i < 3; i++) {
            for(int j = 0; j < 3; j++) {
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }
    }
}
