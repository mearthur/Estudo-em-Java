public class OperadoresAritmeticos {
    public static void main(String[] args) {

        int x = 15;
        int y = 5;

        int soma = x + y;    //Adição
        System.out.println("Soma: " + soma);

        int subtracao = x - y;   // Subtração
        System.out.println("Subtração: " + subtracao);

        int multiplicao = x * y;   //Multiplicação
        System.out.println("Multiplicação: " + multiplicao);

        int divisao = x / y;  // Divisão
        System.out.println("Divisão: " + divisao);

        int modulo = x % y; //Móduo (Resto da divisão)
        System.out.println("Módulo: " + modulo);

        //Operadores de Incremento e Decremento
        int incremento = 10;
        int decremento = 10;

        incremento++; // Incremento (incrementa em 1)
        System.out.println("Valor após incremento: " + incremento);

        decremento--; // Decremento (Subtrai em 1)
        System.out.println("Valor após Descremento: " + decremento);

        // int exponencial = x ** 2;
    }
}
