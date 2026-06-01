public class Vector {
    public static void main (String [] args) {
        int[] numbers = {1, 2, 3, 4, 5}; //Inicialização com valores
        String[] names = {"Nicolle", "Bob", "Charlie"}; // Inicialização com valores

        int[] numeros = new int[5]; // Inicialização de um vator de 5 inteiros
        numeros[0] = 10;
        numeros[1] = 11;
        numeros[2] = 0;
        numeros[3] = 5;
        numeros[4] = 20;

        String[] nomes = new String[3]; // Inicialização de um vetor de 3 strings
        nomes[0] = "Nicolle";
        nomes[1] = "Nicolle";
        nomes[2] = "Nicolle";

        // mostrar
        System.out.println("Vetor de números inic valores: "+ numbers);
        System.out.println("Vetor de números inic manualmente: "+ numeros);

        // percorrer
        System.out.println("Valores do vetor usando FOR");
        for (int i = 0; i < numbers.length; i++) {
            System.out.println("ELementos na Posição [" + i + "]:" + numbers[i]);
        }
        for (int i = 0; i < names.length; i++) {
            System.out.println("Elementos na Posição [" + i + "]:" + names[i]);
        }
    }
}
