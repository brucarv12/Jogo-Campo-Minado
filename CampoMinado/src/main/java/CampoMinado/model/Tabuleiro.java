package CampoMinado.model;

public class Tabuleiro {
    private Celulas[][] matrizTabuleiro; // fazendo ligacao entre celulas e tabuleiro

    public Tabuleiro() { // construtor do tabuleiro
        matrizTabuleiro = new Celulas[9][9];
        criarCelulas();
        colocarBomba();
        bombasVizinhas();
    }

    public void criarCelulas() {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++){
                matrizTabuleiro[i][j] = new Celulas(); // new Celulas() - cria um objeto
            }
        }
    }

    public void colocarBomba() {
         int bombasColocadas = 0;

         while (bombasColocadas < 10) { // cria um looping de ate 10 bombas
             int linha = (int) (Math.random() * 9); // gera as posicoes da bombas aleatoriamente
             int coluna = (int) (Math.random() * 9);

             if (!matrizTabuleiro[linha][coluna].temBomba()) { // se na coluna ou linha nao tiver bomba, acresenta uma
                 matrizTabuleiro[linha][coluna].colocarBomba();
                 bombasColocadas++;
             }
         }
    }

    public void bombasVizinhas() {
        for (int i = 0; i < 9; i++){
            for (int j = 0; j < 9; j++) {

                if (matrizTabuleiro[i][j].temBomba()) {
                    // percorre os vizinhos das linhas e colunas
                    for (int linha = i  - 1; linha <= i +1; linha++) {
                        for (int coluna = j - 1; coluna <= j; coluna++) {

                            // verifica se esta dentro do tabuleiro
                            if (linha >= 0 && linha < 9 && coluna >= 0 && coluna < 9) {
                                if (!matrizTabuleiro[linha][coluna].temBomba()) {
                                    matrizTabuleiro[linha][coluna].incrementarBombasVizinhas();
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public void revelarCelulas(int i, int j) {

        Celulas celula = matrizTabuleiro[i][j];

        if(celula.isRevelada())
            return;

        celula.revelar();

        if (celula.temBomba()) {
            System.out.println("game over bebezinha");
            return;
        }

        if (celula.getBombasVizinhas() == 0) {
            for (int linha  = i -1; linha <= i + 1; linha++) {
                for (int coluna = j - 1; coluna <= j + 1; coluna++) {

                    if (linha >= 0 && linha < 9 && coluna >= 0 && coluna < 9) {
                        if (linha == i && coluna == j) continue;

                        Celulas vizinha = matrizTabuleiro[linha][coluna];

                        if (!vizinha.isRevelada() && !vizinha.temBomba()) {
                            vizinha.revelar();
                            if (vizinha.getBombasVizinhas() == 0) {
                                revelarCelulas(linha, coluna);
                            }
                        }
                    }
                }
            }
        }
    }

    public Celulas getCelulas(int i, int j) {
        return matrizTabuleiro[i][j];
    }

    public void imprimir() {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {

                Celulas c = matrizTabuleiro[i][j];

                if (!c.isRevelada()) {
                    System.out.print("⬛ ");
                }
                else if (c.temBomba()) {
                    System.out.print(" \uD83D\uDCA3 ");
                }
                else {
                    System.out.print(c.getBombasVizinhas() + " ");
                }
            }
            System.out.println();
        }
    }
}

