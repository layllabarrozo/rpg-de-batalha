package view;

import javax.swing.JFrame;

public class TelaInicial extends JFrame {
	
	public TelaInicial() {
		//define o título da janela
		setTitle("battle animations");
		//define as dimencoes
		setSize(960, 640);
		//encerra o programa ao fechar janela
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		PainelInicial painel = new PainelInicial();

		setContentPane(painel);
		
		//centraliza a janela na tela
		setLocationRelativeTo(null);
		//impede que o usuario redimencione a janela
		setResizable(false);
	}
}
