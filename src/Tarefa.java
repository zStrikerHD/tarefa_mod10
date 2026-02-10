import java.util.Scanner;

/**
 * @author Giovani
 */

public class Tarefa {
    public static void main(String args[]) {
        Scanner s = new Scanner(System.in);

        int somaNotas = 0;

        for(int i = 1; i <=4;i++) {
            System.out.println("Digite sua nota: " + i + ":");
            somaNotas += s.nextInt();
        }

        int media = somaNotas /4;

        String resultadoFinal = getResultado(media);
        System.out.println(resultadoFinal);
    }

    public static String getResultado(int media){

        if (media >= 7) {
            return "Parabéns, você passou!";
        } else if (media >= 5) {
            return "Ficou de recuperação";
        } else {
            return "Você reprovou";
        }
    }
}
