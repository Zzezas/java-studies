package TiposDeDados;

public class DadosNaoPrimitivos {
    static void main(String[] args) {
        //Tudo que for digitado aqui dentro vai ser compilado pelo java.

        /**
         * Dados não primitivos: String, Array, Class, enum
         * Objetivo: Criar um ninja e atribuir métodos a ele.
         */

        String nome = "Naruto";
        String nomeUpperCase = nome.toUpperCase(); //Colocar tudo em caixa alta.
        System.out.println(nome);
        System.out.println("Esse nome está em caixa alta: " + nomeUpperCase);

        String aldeia = "Folha";
        String aldeiaLowerCase = aldeia.toLowerCase();
        System.out.println(aldeia);
        System.out.println("Esse texto está em lower case: " + aldeiaLowerCase);
    }
}
