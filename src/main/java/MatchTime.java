public class MatchTime {
    private final int minuto;
    private final int segundo;
    private final int acrescimo;

    public MatchTime(int minuto, int segundo, int acrescimo) {
        if (minuto < 0 || segundo < 0 || segundo > 59 || acrescimo < 0) {
            throw new IllegalArgumentException("Tempo de jogo inválido.");
        }
        this.minuto = minuto;
        this.segundo = segundo;
        this.acrescimo = acrescimo;
    }

    public int getMinuto() {
        return minuto;
    }

    public int getSegundo() {
        return segundo;
    }

    public int getAcrescimo() {
        return acrescimo;
    }
}