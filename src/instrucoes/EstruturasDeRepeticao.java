package instrucoes;

public class EstruturasDeRepeticao {
    public static void main(String[] args) {
        // 1.Estrutura for
        System.out.println("Estrutura for:");
        for (int i = 1; i <= 5; i++) {
            System.out.println("i = " + i);
        }

        System.out.println(" ");


        // 2. Estrutura while
        System.out.println("Estrutura while: ");
        int j = 1;
        while (j <= 5) {
            System.out.println("j = " + j);
            j++;
        }

        System.out.println(" ");

        // 3. Estrutura do-while
        System.out.println("Estrutura do-while:");
        int k = 1;
        do {
            System.out.println("k = " + k);
            k++;
        } while (k <= 5);
    }
}
