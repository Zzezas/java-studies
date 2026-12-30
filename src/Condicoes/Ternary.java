package Condicoes;

public class Ternary {
    static void main(String[] args) {
        /**
         * São maneiras de reduzir o codigo
         * variavel = (condição) ? valorSeVerdadeiro : valorSeFalso;
         */

        short numeroDeMissoes = 11;
        String nivel = (numeroDeMissoes >= 10) ? "Esse ninja esta com mais de 10 missoes" : "Esse ninja tem menos de 10 missoes";
        System.out.println(nivel);
    }
}
