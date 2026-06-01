package funcoes;

public class PassagemDeParamentros {
    // Metodo que tenta modificar um valor primitivo (passagem por valor)
    public static void modificarValor(int numero) {
        numero = numero * 2; //Esta alteração não afetará a variável original
        System.out.println("Dentro do método (valor primitivo): " + numero);
    }


    // Metodo que modifica um objeto (passagem por referencia)
    public static void modificarObjeto(Pessoa pessoa) {
        pessoa.nome = "João"; // Modifica o estado do objeto, o que será refletido fora do metodo
    }

    // Metodo que tenta reatribuir uma refência (não afeta a referencia original)
    public static void reatribuiObjeto(Pessoa pessoa){
        pessoa = new Pessoa(); // Tenta criar um novo objeto, mas não afeta a referência original
        pessoa.nome = "Maria"; // Este nome não será refletido fora do metodo
    }

    public static void main(String[] args) {
        // Passagem por valor (primitivo)
        int numero = 10;
        System.out.println("Antes do metodo ( valor primitivo ): " + numero);
        modificarValor(numero);
        System.out.println("Depois do metodo ( valor primitivo ): " + numero);


        // Passagem por referencia (objetos)
        Pessoa pessoa = new Pessoa();
        pessoa.nome = "Carlos";
        System.out.println("\nAntes do metodo (Obejto): " + pessoa.nome);
        modificarObjeto(pessoa);
        System.out.println("\nDepois do metodo (Obejto): " + pessoa.nome);

        // Tentativa de reatribuição de referencia
        reatribuiObjeto(pessoa);
        System.out.println("\nApos tentar reatribuir (Obejto): " + pessoa.nome);
    }
}

class Pessoa {
    String nome;
}
