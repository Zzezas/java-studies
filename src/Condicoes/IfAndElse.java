package Condicoes;

public class IfAndElse {
    static void main(String[] args) {

        /**
         * If e Else - Condições
         * Objetivo: Passar o ninja de nivel de acordo com o numero de missoes
         */

        String nome = "Naruto Uzumaki";
        int idade = 16;
        boolean hokage = false;
        short numeroDeMissoes = 14;
        String rank;

        if(numeroDeMissoes > 10 && idade > 15) {
            System.out.println("Rank : Chunin");
        }else if(numeroDeMissoes >= 20) {
            System.out.println("Rank : Jounin");
        } else {
            System.out.println("Rank : Gennin");
        }
    }
}
