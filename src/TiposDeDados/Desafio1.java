package TiposDeDados;

public class Desafio1 {
    static void main(String[] args) {

        //Ninja 1

        String ninja1 = "Naruto";
        int idade1 = 15;
        String missao1 = "Defender do Orochimaru";
        char nivel1 = 'S';
        String status1 = "Em andamento";

        //Verificar nivel da missao e idade do ninja
        if(idade1 <= 15) {
            if(nivel1 == 'C' || nivel1 == 'D') {
                status1 = "Concluida";
            } else {
                status1 = "Não conclúida, idade insuficiente";
            }
        }

        System.out.println("-------------------------------------------------------------------------");

        System.out.println("Ninja: " + ninja1);
        System.out.println("Idade: " + idade1);
        System.out.println("Missão: " + missao1);
        System.out.println("Nivel da missão: " + nivel1);
        System.out.println("Status atual da missão: " + status1);



        //Ninja 2

        String ninja2 = "Sasuke";
        int idade2 = 16;
        String missao2 = "Defender do Orochimaru";
        char nivel2 = 'S';
        String status2 = "Em andamento";

        if(idade2 > 15) {
            if(nivel2 == 'C' || nivel2 == 'D') {
                status2 = "Concluida";
            } else {
                status2 = "Não conclúida, idade insuficiente";
            }
        }

        System.out.println("-------------------------------------------------------------------------");

        System.out.println("Ninja: " + ninja2);
        System.out.println("Idade: " + idade2);
        System.out.println("Missão: " + missao2);
        System.out.println("Nivel da missão: " + nivel2);
        System.out.println("Status atual da missão: " + status2);

        //Ninja 3

        String ninja3 = "Sakura";
        int idade3 = 14;
        String missao3 = "Defender do Orochimaru";
        char nivel3 = 'S';
        String status3 = "Em andamento";

        if(idade3 < 15) {
            if(nivel3 == 'C' || nivel3 == 'D') {
                status3 = "Concluida";
            } else {
                status3 = "Não conclúida, idade insuficiente";
            }
        }

        System.out.println("-------------------------------------------------------------------------");

        System.out.println("Ninja: " + ninja3);
        System.out.println("Idade: " + idade3);
        System.out.println("Missão: " + missao3);
        System.out.println("Nivel da missão: " + nivel3);
        System.out.println("Status atual da missão: " + status3);
    }
}
