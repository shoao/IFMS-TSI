public class Ex9{
    public static void main(String[] args){
        int[] vetor = {3,25,1,58,97,43,65,32,27,19,10,6,88,13,34,57,89,87};
        int[][] matriz = new int[3][6];
        int aux = 0;

        for(int i = 0; i < matriz.length; i++){
            for (int j = 0; j < 6; j++){
                matriz[i][j] = vetor[aux];
                aux += 1;
            }
        }

        System.out.println(matriz[2][5]);
    }

}
