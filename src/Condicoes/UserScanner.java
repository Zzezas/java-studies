package Condicoes;

import java.util.Scanner;

public class UserScanner {
    static void main(String[] args) {
        /**
         * Scanner = É um jeito de trazer o usuario para dentro da aplicação.
         * Um só scanner da pra trabalhar usando várias variaveis
         * Objetivo: O usuario vai criar um ninja e vamos validar os dados.
         */

        //Abrir o Scanner
        Scanner caixaDeTexto = new Scanner(System.in);

        //Receber o nome do ninja
        System.out.println("Escreva aqui o nome do ninja: ");
        String nomeDoNinja = caixaDeTexto.nextLine();

        System.out.println("O nome do ninja é: " + nomeDoNinja);

        //Receber a idade do ninja
        System.out.println("Escreva aqui a idade do seu ninja: ");
        int idadeDoNinja = caixaDeTexto.nextInt();

        System.out.println("A idade do ninja é: " + idadeDoNinja);

        //Tratamento de dados
        if(idadeDoNinja >= 18){
            System.out.println("Esse ninja é maior de idade e pode ir em missões mais complexas");
        } else {
            System.out.println("Esse ninja ainda é muito novo, deve ter cuidado ao selecionar as missões para ele");
        }



        caixaDeTexto.close();
        //Fechar sempre o scanner
    }
}
