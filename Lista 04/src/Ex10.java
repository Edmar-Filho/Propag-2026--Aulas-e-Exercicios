public class Ex10 {

    public static void main(String[] args) {
        //criação de um vetor de 10 números inteiros
        int[] numeros = new int[10];
        //preenchimento do vetor com números aleatórios entre 1 e 100
        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = (int) (Math.random() * 100) + 1;
        }

        //exibir os números do vetor
        System.out.println("Números do vetor:");
        for (int i = 0; i < numeros.length; i++) {
            System.out.print(numeros[i] + " ");
        }

        //utilização do bubble sort para ordenar o vetor em ordem crescente
        for (int i = 0; i < numeros.length - 1; i++)
        {
            for (int j = 0; j < numeros.length - 1 - i; j++) {
                if (numeros[j] > numeros[j + 1]) {
                    int temp = numeros[j];
                    numeros[j] = numeros[j + 1];
                    numeros[j + 1] = temp;
                }
            }
        }
        //exibir os números do vetor ordenados
        System.out.println("\nNúmeros do vetor ordenados:");
        for (int i = 0; i < numeros.length; i++) {
            System.out.print(numeros[i] + " ");
        }
        
    }

}
