package CampoMinado.view;

import CampoMinado.model.Celulas;
import CampoMinado.model.Tabuleiro;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Interface extends JFrame {

    private JButton[][] botoes;
    private Tabuleiro tabuleiro;
    private int pontos = 0;
    private JLabel labelPontos;
    private Timer timer;
    private int tempo = 0;
    private JLabel labelTime;

    public Interface() {
        super("Campo minadinho");
        setLayout(new BorderLayout());

        tabuleiro = new Tabuleiro();
        botoes = new JButton[9][9];

        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout());

        JButton btnReset = new JButton("Reset");
        btnReset.addActionListener(e -> resetarJogo());
        labelTime = new JLabel("Tempo: 0");
        labelPontos = new JLabel("Pontos: 0");

        timer = new Timer(1000, e -> {
            tempo++;
            labelTime.setText("Tempo: " + tempo);
        });

        panel.add(btnReset);
        panel.add(labelTime);
        panel.add(labelPontos);

        add(panel, BorderLayout.NORTH);

        JPanel painelTabuleiro = new JPanel();
        painelTabuleiro.setLayout(new GridLayout(9,9));

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                JButton botao = new JButton();
                botao.setPreferredSize(new Dimension(40, 40));
                botao.setFont(new Font("Arial", Font.BOLD, 12));
                botao.setBackground(Color.lightGray);

                final int linha = i;
                final int coluna = j;

                botao.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        clicarCelula(linha, coluna);
                    }
                });
                botoes[i][j] = botao;
                painelTabuleiro.add(botao);
            }
        }

        add(panel, BorderLayout.NORTH);
        add(painelTabuleiro, BorderLayout.CENTER);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setVisible(true);
        setResizable(false);
    }

    private void resetarJogo() {
        tabuleiro = new Tabuleiro();
        pontos = 0;

        labelPontos.setText("Pontos: 0");

        timer.stop();
        tempo = 0;
        labelTime.setText("Tempo: " + 0);

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                JButton b=  botoes [i][j];

                b.setText("");
                b.setBackground(Color.LIGHT_GRAY);
                b.setForeground(Color.BLACK);

                b.setEnabled(true);
                b.setFocusable(true);
                b.setBorderPainted(true);
            }
        }
    }

    private boolean verificarVitoria() {
        for (int i =0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                Celulas c = tabuleiro.getCelulas(i,j);

                if (!c.temBomba() && !c.isRevelada()) {
                    return false;
                }
            }
        }
        return false;
    }

    private void clicarCelula(int i, int j) {
        tabuleiro.revelarCelulas(i, j);
        atualizarBotoes();

        if (tabuleiro.getCelulas(i,j).temBomba()) {
            timer.stop();
            JOptionPane.showMessageDialog(this, "💥 Game Over 💥");
            mostrarBombas(); // aqui ja bloqueia o gameover
            return;
        }

        if (verificarVitoria()) {
            timer.stop();
            JOptionPane.showMessageDialog(this, "PARABENS!!! VOCÊ VENCEUUU");
            bloquearTabuleiro();
        }

        if (!timer.isRunning()) {
            timer.start();
        }

        if (tabuleiro.getCelulas(i,j).temBomba()) {
            timer.stop();
            mostrarBombas();
        }
    }

    private void bloquearTabuleiro() {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j <9; j++) {
                botoes[i][j].setEnabled(false);
            }
        }
    }

    private void atualizarBotoes() {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                Celulas c = tabuleiro.getCelulas(i, j) ;
                JButton b = botoes[i][j];

                if (c.isRevelada() &&  b.isEnabled()) {

                    if (c.temBomba()) {
                        b.setText("*");
                        b.setForeground(Color.black);
                        b.setBackground(Color.red);
                    }
                    else if (c.getBombasVizinhas() > 0) {
                        b.setText(String.valueOf(c.getBombasVizinhas()));
                        b.setBackground(Color.gray);
                        b.setForeground(Color.blue);
                    }
                    else {
                        b.setText(" ");
                        b.setBackground(Color.gray);

                        pontos += 1;
                    }

                    labelPontos.setText("Pontos: " + pontos);
                    b.setEnabled(false);
                }
            }
        }
    }

    private void mostrarBombas() {
        for (int i =0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                Celulas c = tabuleiro.getCelulas(i, j);
                JButton b = botoes[i][j];

                if (c.temBomba()) {
                    b.setText("*");
                    b.setFont(new Font("Arial", Font.BOLD, 6));
                    b.setBackground(Color.pink);
                    b.setForeground(Color.black);
                }
                b.setEnabled(false); // bloqueia que os botoes sejam clicados ao dar game over
            }
        }
    }

    public static void main(String[] args) {
        new Interface();
    }

}