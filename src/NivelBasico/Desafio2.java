package NivelBasico;

import java.util.Scanner;

public class Desafio2 {
    static void main(String[] args) {
        int max = 5;
        String[] ninjas = new String[max];
        Scanner scanner = new Scanner(System.in);
        int cadastrados = 0;

        System.out.println("Escolha qual opção você deseja: ");
        System.out.println("1 - Cadastrar Ninja");
        System.out.println("2 - Consultar Ninjas cadastrados");
        System.out.println("3 - Encerrar o programa");
        int op = scanner.nextInt();

        while(op != 3) {
            switch (op) {
                case 1:
                    System.out.println("Você escolheu cadastrar um novo ninja.");
                    if(cadastrados < max){
                        System.out.println("Insira o nome para cadastrar: ");
                        String nomeNinja = scanner.nextLine();
                        ninjas[cadastrados] =nomeNinja;
                        cadastrados++;
                        System.out.println("Ninja cadastrado com sucesso");
                    } else{
                        System.out.println("A lista de ninjas está cheia.");
                    }
                    break;
                case 2:
                    if(cadastrados == 0){
                        System.out.println("Nenhum ninja encontrado");
                    } else{
                        System.out.println("============= Lista de Ninjas ===============");
                        for (int i = 0; i < ninjas.length; i++) {
                            System.out.println(ninjas[i]);
                        }
                    }
                    break;
                case 3:
                    System.out.println("Você escolheu sair.");
                    break;
                default:
                    System.out.println("Opção invalida");
            }
        }
    }
}
