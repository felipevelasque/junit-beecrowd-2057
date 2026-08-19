import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int saida = scanner.nextInt();
        int tempoViagem = scanner.nextInt();
        int fusoHorario = scanner.nextInt();

        CalculadoraFusoHorario calculadora = new CalculadoraFusoHorario();

        int resultado = calculadora.calcularHoraChegada(
                saida,
                tempoViagem,
                fusoHorario
        );

        System.out.println(resultado);

        scanner.close();
    }
}