public class Atividade1 {

    public static void main(String[] args) {

        // Declaração de variáveis primitivas
        int idade = 25;
        double salario = 3500.75;
        char categoria = 'A';
        boolean possuiCarteira = true;

        // Estrutura de controle condicional (if-else)
        if (idade >= 18) {
            System.out.println("Pessoa maior de idade.");
        } else {
            System.out.println("Pessoa menor de idade.");
        }

        // Estrutura de repetição (for)
        for (int i = 1; i <= 3; i++) {
            System.out.println("Executando etapa " + i);
        }

        // Tratamento de exceção
        try {
            int[] valores = {10, 20, 30};
            System.out.println(valores[5]); // Índice inválido
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Erro: índice do array não existe.");
        }

        // Vetor (array)
        int[] notas = {80, 90, 75, 88};

        for (int nota : notas) {
            System.out.println("Nota registrada: " + nota);
        }

        // Matriz 2x4
        int[][] tabela = {
                {1, 2, 3, 4},
                {5, 6, 7, 8}
        };

        System.out.println("Conteúdo da matriz:");

        for (int i = 0; i < tabela.length; i++) {
            for (int j = 0; j < tabela[i].length; j++) {
                System.out.print(tabela[i][j] + " ");
            }
            System.out.println();
        }
    }
}
