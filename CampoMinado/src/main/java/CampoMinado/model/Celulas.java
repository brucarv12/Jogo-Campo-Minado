package CampoMinado.model;

public class Celulas {
    private boolean temBomba;
    private boolean marcada; // bandeiras
    private boolean revelada;
    int bombasVizinhas;

    public Celulas() {
        temBomba = false;
        marcada = false;
        revelada = false;
        bombasVizinhas = 0;
    }

    public void colocarBomba() {
        temBomba = true;
    }

    public boolean temBomba() {
        return temBomba;
    }

    public void alternarMarcada() {
        if (!revelada) {
            marcada = !marcada;
        }
    }

    public void revelar() {
        if (!marcada) {
            revelada = true;
        }
    }

    public boolean isMarcada() {
        return marcada;
    }

    public boolean isTemBomba() {
        return temBomba;
    }

    public boolean isRevelada() {
        return revelada;
    }

    public int getBombasVizinhas() {
        return bombasVizinhas;
    }

    public void incrementarBombasVizinhas() {
        bombasVizinhas++;
    }

    public Celulas[][] tabuleiro;
}
