package Condicoes;

public class Loops {
    static void main(String[] args) {

        /**
         * Laços de repetição: Vão repetir infinitamente ou até você colocar alguma codição para parar
         * While = For
         */

        //while (condicao) {tudo aqui vai acontecer}

        int numeroDeClones = 0;
        int numeroMaxDeClones = 40;

//        while(numeroDeClones <= numeroMaxDeClones){
//            numeroDeClones++;
//            System.out.println("O Naruto fez clone das sombras " + numeroDeClones);
//        }


        //For

        for (int i = 0; i <= numeroMaxDeClones; i++) {
            System.out.println("O naruto fez: " + i + " Clones das sombras");
        }

    }
}
