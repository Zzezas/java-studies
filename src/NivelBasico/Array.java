package NivelBasico;

public class Array {
    static void main(String[] args) {

        String[] ninja = new String[6];
        ninja[0] = "Naruto";
        ninja[1] = "Sakura";
        ninja[2] = "Sasuke";

        System.out.println(ninja[2]);



        //Redeclaração de array
        //Sempre que estiver redeclarando, o espaço de memoria anterior é jogado no lixo
        //Então ao sobrescrever é criado um novo espaço na memória.
        //No caso é um novo array, o array antigo não existe mais.

        ninja = new String[7];
        ninja[0] = "Hashirama";
        ninja[1] = "Tobirama";
        ninja[2] = "Hiruzen";
        ninja[3] = "Minato";
        ninja[4] = "Tsunade";
        ninja[5] = "Kakashi";
        ninja[6] = "Naruto";

        for (int i = 0; i < 7; i++) {
            System.out.println(ninja[i]);
        }


    }
}
