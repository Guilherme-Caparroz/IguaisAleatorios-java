import java.util.Random;

public class IguaisAleatorios {
    public static void main(String[] args) {

        Random aleatorio = new Random();
        int numero1, numero2;
        int tentativas = 0;

        do {
            numero1 = aleatorio.nextInt(1, 1001);
            numero2 = aleatorio.nextInt(1, 1001);
            tentativas++;
        } while (numero1 != numero2);

        System.out.println("Após " + tentativas + " tentativas, os dois números gerados são iguais a " + numero1);
        System.out.println("Criado por Guilherme Caparroz");
    }
}