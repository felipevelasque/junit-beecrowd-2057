public class CalculadoraFusoHorario {

    public int calcularHoraChegada(int saida, int tempoViagem, int fusoHorario) {
        int chegada = saida + tempoViagem + fusoHorario;

        return (chegada + 24) % 24;
    }
}