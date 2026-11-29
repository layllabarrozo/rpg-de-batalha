package view;

import javax.swing.JFrame;

import to.Player;
import to.Batalha;

public class TelaBatalha extends JFrame {
    private Player jogador1;
    private Player jogador2;
    private Personagem personagem1;
    private Personagem personagem2;
    private PainelBatalha painel;

    public TelaBatalha(Player jogador1, Player jogador2, Personagem personagem1, Personagem personagem2) {
        this.jogador1 = jogador1;
        this.jogador2 = jogador2;
        this.personagem1 = personagem1;
        this.personagem2 = personagem2;

        Batalha batalha = new Batalha(jogador1, jogador2);

        PainelBatalha painel = new PainelBatalha(batalha, personagem1, personagem2, jogador1, jogador2, this);

        add(painel);

        setTitle("Tiny Heroes - Batalha");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        pack();
    }
    
    public void voltarParaSelecao() {
        TelaSelecao telaSelecao = new TelaSelecao();
        telaSelecao.setVisible(true);
        this.dispose();
    }
}
