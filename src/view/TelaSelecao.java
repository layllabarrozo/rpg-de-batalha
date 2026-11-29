package view;

import javax.swing.JFrame;

public class TelaSelecao extends JFrame {

    public TelaSelecao() {
        setTitle("Seleção de Personagens");
        setSize(960, 640);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        PainelSelecao painel = new PainelSelecao();
        setContentPane(painel);
    }
}