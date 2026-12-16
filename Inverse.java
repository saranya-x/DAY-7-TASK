
 class Inverse {
    public static void main(String[] args) {

        double[][] a = {
            {2, 4},
            {5, 3}
        };

        double det = a[0][0] * a[1][1] - a[0][1] * a[1][0];

        if (det == 0) {
            System.out.println("Inverse doesn't exist");
        }
        else {
            System.out.println("Inverse exists");

            double temp = a[0][0];
            a[0][0] = a[1][1];
            a[1][1] = temp;

            a[0][1] = -a[0][1];
            a[1][0] = -a[1][0];

            System.out.println("Inverse Matrix:");

            for (int i = 0; i <a.length; i++) {
                for (int j = 0; j <a[0].length; j++) {
                    System.out.print(a[i][j] / det + " ");
                }
                System.out.println();
            }
        }
    }
}
