public class Ex8{
    public static void main(String[] args){
        int[] vetor1 = {1,2,3,4,5};
        int[] vetor2 = {1,2,3,4,5,6,7,8,9,10};
        int[][] matriz =
        {
            {0,2,3},
            {3,2,1},
            {2,4,6},
            {1,3,5}
        };

        int menor = Integer.MAX_VALUE;
        int maior = 0;

        for (int i = 0; i < vetor1.length; i++){
            if (vetor1[i] > maior){
                maior = vetor1[i];
            }
        }

        for (int i = 0; i < vetor2.length; i++){
            if (vetor2[i] < menor){
                menor = vetor2[i];
            }
        }

        int mult = maior * menor;
        int soma_pares = 0;
        int qnt_elementos = 0;

        for (int i = 0; i < matriz.length; i++){
            for (int j = 0; j < 3; j++){
                matriz[i][j] = matriz[i][j] + mult;
                if (matriz[i][j] % 2 == 0){
                    soma_pares += matriz[i][j];
                }
                if (matriz[i][j] >= 1 && matriz[i][j] <= 5){
                    qnt_elementos += 1;
                }
            }
        }

        System.out.println("Soma dos elementos pares da matriz resultante: " + soma_pares);
        System.out.println("Quantidade de elementos entre 1 e 5: " + qnt_elementos);

    }
}
