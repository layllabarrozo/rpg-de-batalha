package view;

import javax.swing.JFrame;

public class TelaPlacar extends JFrame {

    public TelaPlacar() {

        setTitle("Tiny Heroes - Placar");
        setSize(960, 640);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        PainelPlacar painel = new PainelPlacar();

        setContentPane(painel);

        setLocationRelativeTo(null);
        setResizable(false);
    }
}

