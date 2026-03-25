public class prod{
    public static void main(String[] args) {
        double sum = 0;
        double sum2 = 0;
        int count = 0;

        int[][] arr = {
                {2, 3, 4},
                {5, 6, 7},
                {8, 9, 1}
        };

        int[][] arr2 = {
                {3, 4, 5},
                {7, 8, 9},
                {2, 1, 3}


};
        int i = 0;
        int j = 2;
        int product = 1;

        while (i < 3) {
            product *= arr[i][j];
            i++;
            j--;

        }

        int y = 0;
        int z = 2;
        int product2 = 1;

        while (y < 3) {
            product2 *= arr2[y][z];
            y++;
            z--;

        }
       int final_product = product * product2;

        System.out.println("THE PRODUCT IS: " + final_product);

        int product_difference = product - product2;
        System.out.println("THE DIFFERENCE IS: " + product_difference);


        for(int s = 0; s < arr.length; s++){
            for(int t = 0; t < arr.length; t++){
                sum += arr[s][t];
                sum2 += arr2[s][t];
                count++;
                int temp = arr[s][t];
                arr[s][t] = arr2[s][t];
                arr2[s][t] = temp;
            }
        }
      double average = sum/count;
        double average2 = sum2/count;

    }
}

