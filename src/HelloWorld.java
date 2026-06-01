public class HelloWorld {

    public static void main(String [] args){
        System.out.println("Hello World!");

        // 8bits, intervalo de -128 a 127
        byte oitoBits = 100;
        System.out.println(oitoBits);

        // 16bits, intervalo de -32,768 a 32,767
        short numeroMuitoPequeno = 32;
        System.out.println(numeroMuitoPequeno);

        // 32bits, intervalo de -2^31 a 2^31-1
        int inteiro = 32000;
        System.out.println(inteiro);

        // 64bits, ponto flutuante de precisão simples
        long numeroMuitoGrande = 164000;
        System.out.println(numeroMuitoGrande);

        // 32bits, ponto flutuante de precisão simples
        float decimalSimples = 31;
        System.out.println(decimalSimples);

        // 64bits, ponto flutuante de precisão dupla
        double decimalPreciso = 34.5;
        System.out.println(decimalPreciso);

        // 16bits, caracter, Unicode
        char caractere = 'a';
        System.out.println(caractere);

        // true or false
        boolean test = true;
        System.out.println(test);

    }
}
