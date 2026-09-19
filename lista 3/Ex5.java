public class Ex5{
    public static void main(String[] args){
        int[][] matriz = {
            {7, 2, 9, 4, 1, 8, 5, 10, 3, 6},
            {3, 10, 6, 1, 8, 4, 9, 2, 7, 5}, // 2
            {8, 5, 1, 7, 3, 10, 6, 4, 9, 2},
            {2, 9, 4, 6, 10, 3, 7, 5, 1, 8},
            {10, 6, 8, 2, 5, 9, 1, 7, 4, 3},
            {4, 1, 7, 10, 6, 2, 8, 3, 5, 9},
            {9, 3, 5, 8, 2, 7, 4, 1, 10, 6},
            {6, 8, 2, 5, 9, 1, 10, 6, 3, 4}, // 8
            {1, 7, 10, 3, 4, 6, 2, 9, 8, 5},
            {5, 4, 3, 9, 7, 5, 6, 8, 2, 10}
        };

        int aux = 0;

        for (int i = 0; i < matriz.length; i++){
            for (int j = 0; j < matriz.length; j++){
                if (i == 1){
                    aux = matriz[7][j];
                    matriz[7][j] = matriz[i][j];
                    matriz[i][j] = aux;
                }
                if (j == 3){
                    aux = matriz[i][9];
                    matriz[i][9] = matriz[i][j];
                    matriz[i][j] = aux;
                }
            }
        }

        // System.out.println(matriz[1][9]);
        System.out.println(matriz[0][9]);
    }
}
