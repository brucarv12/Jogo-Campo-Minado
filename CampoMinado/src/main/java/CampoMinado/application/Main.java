package CampoMinado.application;

import CampoMinado.model.Tabuleiro;

public class Main {
    public static void main(String[] args) {
        Tabuleiro tabuleiro = new Tabuleiro();
        tabuleiro.revelarCelulas(0, 0);
        tabuleiro.imprimir();
    }
}