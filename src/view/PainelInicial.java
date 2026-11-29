package view;

import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.Color;
import java.awt.Font;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import javax.swing.SwingUtilities;
import java.io.InputStream;


public class PainelInicial extends JPanel {
	private JButton botaoJogar;
	private JButton botaoSair;
	private JButton botaoComoJogar;
	private Font fonteMinecraft;
	private JButton botaoPlacar;
	
	public PainelInicial() {
		//permite posicionar os botões manualmente
		setLayout(null);
		carregarFonteMinecraft();
		
		botaoJogar = new JButton("JOGAR");
		botaoComoJogar = new JButton("COMO JOGAR");
		botaoPlacar = new JButton("PLACAR");
		botaoSair = new JButton("SAIR");
		
		
		// Posição e tamanho dos botões
		botaoJogar.setBounds(380, 290, 200, 50);
		botaoComoJogar.setBounds(380, 360, 200, 50);
		botaoPlacar.setBounds(380, 430, 200, 50);
		botaoSair.setBounds(380, 500, 200, 50);

	    // Aparência
	    configurarBotao(botaoJogar);
	    configurarBotao(botaoComoJogar);
	    configurarBotao(botaoSair);
	    configurarBotao(botaoPlacar);

	    // Ação do botão SAIR
	    botaoSair.addActionListener(e -> System.exit(0));
	    botaoComoJogar.addActionListener(e -> mostrarInstrucoes());
	    botaoPlacar.addActionListener(e -> {
	        TelaPlacar tela = new TelaPlacar();
	        tela.setVisible(true);
	    });
	    botaoJogar.addActionListener(e -> {
	        TelaSelecao selecao = new TelaSelecao();
	        selecao.setVisible(true);

	        // Fecha a tela inicial
	        SwingUtilities.getWindowAncestor(this).dispose();
	    }
	    );
	    
	    add(botaoJogar);
	    add(botaoSair);
	    add(botaoComoJogar);
	    add(botaoPlacar);
	}
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Fundo
        g.setColor(new Color(24, 43, 67));
        g.fillRect(0, 0, getWidth(), getHeight());

        // Título
        g.setColor(new Color(245, 215, 110));
        g.setFont(fonteMinecraft.deriveFont(Font.BOLD, 48f));
        g.drawString("BATTLE", 370, 180);
        g.drawString("ANIMATIONS", 310, 130);

        // Subtítulo
        g.setColor(Color.WHITE);
        g.setFont(fonteMinecraft.deriveFont(Font.BOLD, 18f));
        g.drawString("PIXEL BATTLE RPG", 380, 220);
    }
    
    private void configurarBotao(JButton botao) {
        botao.setBackground(new Color(45, 75, 110));
        botao.setForeground(Color.WHITE);
        botao.setFont(fonteMinecraft.deriveFont(Font.BOLD, 20f));
        botao.setFocusPainted(false);
        botao.setBorderPainted(false);
    }
    
    private void mostrarInstrucoes() {

        String instrucoes =
            "OBJETIVO:\n" +
            "Derrote seu adversario reduzindo sua vida a zero.\n\n" +

            "ATACAR:\n" +
            "Causa dano ao adversario e acumula 10 pontos de energia.\n\n" +

            "DEFENDER:\n" +
            "Reduz pela metade o proximo dano recebido e acumula 30 pontos de energia.\n\n" +

            "ESPECIAL:\n" +
            "Consome 50 pontos de energia e causa 40 de dano.\n\n" +

            "TURNOS:\n" +
            "Os jogadores alternam suas acoes durante a batalha.\n\n" +

            "VITORIA:\n" +
            "Vence quem zerar a vida do adversario!";

        javax.swing.JTextArea texto = new javax.swing.JTextArea(instrucoes);

        texto.setEditable(false);
        texto.setLineWrap(true);
        texto.setWrapStyleWord(true);
        texto.setBackground(new Color(24, 43, 67));
        texto.setForeground(Color.WHITE);
        texto.setFont(fonteMinecraft.deriveFont(13f));
        texto.setBorder(
            javax.swing.BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        javax.swing.JScrollPane rolagem = new javax.swing.JScrollPane(texto);

        rolagem.setPreferredSize(new java.awt.Dimension(520, 380));

        javax.swing.JOptionPane.showMessageDialog(this, rolagem, "COMO JOGAR - BATTLE ANIMATIONS", javax.swing.JOptionPane.PLAIN_MESSAGE);
    }
    
    private void carregarFonteMinecraft() {
        try (InputStream recurso = getClass().getResourceAsStream("/font/minecraft_font.ttf")) {
            fonteMinecraft = Font.createFont(Font.TRUETYPE_FONT, recurso).deriveFont(16f);

        } catch (Exception e) {
            System.err.println("Erro ao carregar fonte Minecraft: " + e.getMessage());
            fonteMinecraft = new Font("Monospaced", Font.PLAIN, 16);
        }
    }
}

