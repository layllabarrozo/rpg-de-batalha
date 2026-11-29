package view;

import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.Color;
import java.awt.Font;
import java.io.InputStream;
import javax.swing.JButton;

import to.Player;
import to.Batalha;
import to.Ataque;
import to.Defesa;
import to.Especial;
import to.Movimento;
import dao.Placar;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.IOException;

import javax.swing.Timer;
import java.awt.FontMetrics;

import javax.swing.JTextArea;
import javax.swing.JScrollPane;

public class PainelBatalha extends JPanel {
	private Font fonteMinecraft;
	private JButton botaoAtacar;
	private JButton botaoDefender;
	private JButton botaoEspecial;
	private Batalha batalha;
	
	private BufferedImage spriteJogador1;
	private BufferedImage spriteJogador2;
	
	private BufferedImage ataqueJogador1;
	private BufferedImage ataqueJogador2;
	
	private BufferedImage especialJogador1;
	private BufferedImage especialJogador2;
	
	private BufferedImage especialAtual;

	private int posicaoXEspecial;
	private int posicaoYEspecial;

	private boolean animandoEspecial = false;

	private BufferedImage danoJogador1;
	private BufferedImage danoJogador2;
	
	private BufferedImage spriteAtualJogador1;
	private BufferedImage spriteAtualJogador2;
	
	private Timer timerAnimacao;

	private boolean animando = false;

	private int posicaoXJogador1 = 170;
	private int posicaoXJogador2 = 788;
	
	private Personagem personagem1;
	private Personagem personagem2;
	
	private Player jogador1;
	private Player jogador2;
	
	private BufferedImage spritesheetVida;
	private BufferedImage spritesheetEnergia;
	
	private JTextArea areaHistorico;
	private JScrollPane scrollHistorico;
	
	private boolean batalhaFinalizada = false;
	
	private JButton botaoJogarNovamente;
	
	private TelaBatalha telaBatalha;
	
	private JButton botaoSair;
	
	public PainelBatalha(Batalha batalha, Personagem personagem1, Personagem personagem2, Player jogador1, Player jogador2, TelaBatalha telaBatalha) {
	    this.batalha = batalha;
	    this.personagem1 = personagem1;
	    this.personagem2 = personagem2;
	    this.jogador1 = jogador1;
	    this.jogador2 = jogador2;
	    this.telaBatalha = telaBatalha;
	    
	    setLayout(null);
	    setPreferredSize(new java.awt.Dimension(960, 640));

	    carregarFonteMinecraft();

		botaoAtacar = new JButton("ATACAR");
		botaoDefender = new JButton("DEFENDER");
		botaoEspecial = new JButton("ESPECIAL");
		botaoJogarNovamente = new JButton("JOGAR NOVAMENTE");
		botaoSair = new JButton("SAIR");

		// Posicionamento dos botões
		botaoAtacar.setBounds(35, 455, 195, 65);
		botaoDefender.setBounds(250, 455, 195, 65);
		botaoEspecial.setBounds(35, 535, 195, 65);
		botaoJogarNovamente.setBounds(350, 300, 260, 60);
		botaoSair.setBounds(350, 380, 260, 60);
		
		// Configuração visual
		configurarBotao(botaoAtacar);
		configurarBotao(botaoDefender);
		configurarBotao(botaoEspecial);
		configurarBotao(botaoJogarNovamente);
		configurarBotao(botaoSair);
		
		// Adicionando ao painel
		add(botaoAtacar);
		add(botaoDefender);
		add(botaoEspecial);
		add(botaoJogarNovamente);
		add(botaoSair);
		
		botaoJogarNovamente.setVisible(false);
		botaoSair.setVisible(false);
		
		// Área do histórico
		areaHistorico = new JTextArea();

		areaHistorico.setEditable(false);
		areaHistorico.setFocusable(false);
		areaHistorico.setLineWrap(true);
		areaHistorico.setWrapStyleWord(true);

		areaHistorico.setBackground(new Color(38, 57, 78));
		areaHistorico.setForeground(Color.WHITE);
		areaHistorico.setFont(fonteMinecraft.deriveFont(13f));

		// Rolagem do histórico
		scrollHistorico = new JScrollPane(areaHistorico);

		scrollHistorico.setBounds(500, 445, 440, 170);

		scrollHistorico.setBorder(null);

		scrollHistorico.getViewport().setBackground(
		    new Color(38, 57, 78)
		);

		add(scrollHistorico);
		
		botaoAtacar.addActionListener(e -> animarAtaque());

	    botaoDefender.addActionListener(e -> executarMovimento(new Defesa()));

	    botaoEspecial.addActionListener(e -> animarEspecial());
	    
		botaoSair.addActionListener(e -> System.exit(0));
	    
	    botaoJogarNovamente.addActionListener(e -> {
	        telaBatalha.voltarParaSelecao();
	    });

	    setBackground(new Color(190, 210, 220));
	    
	    spriteJogador1 = carregarSprite(personagem1.getSpriteParado());
	    spriteJogador2 = carregarSprite(personagem2.getSpriteParado());
	    
	    ataqueJogador1 = carregarSprite(personagem1.getSpriteAtaque());
	    ataqueJogador2 = carregarSprite(personagem2.getSpriteAtaque());
	    
	    especialJogador1 = carregarSprite(personagem1.getSpriteEspecial());
	    especialJogador2 = carregarSprite(personagem2.getSpriteEspecial());

	    danoJogador1 = carregarSprite(personagem1.getSpriteDano());
	    danoJogador2 = carregarSprite(personagem2.getSpriteDano());
	    
	    spriteAtualJogador1 = spriteJogador1;
	    spriteAtualJogador2 = spriteJogador2;
	    
	    spritesheetVida = carregarSprite("/imagens/barradevida.png");
	    spritesheetEnergia = carregarSprite("/imagens/barradeenergia.png");
	    
	    
	}


    @Override
    protected void paintComponent(Graphics g) {
    	super.paintComponent(g);

    	// Bloco esquerdo: comandos
    	g.setColor(new Color(24, 43, 67));
    	g.fillRect(0, 400, 480, 240);

    	// Bloco direito: histórico
    	g.setColor(new Color(38, 57, 78));
    	g.fillRect(480, 400, 480, 240);

    	// Título dos comandos
    	g.setColor(Color.WHITE);
    	g.setFont(fonteMinecraft.deriveFont(Font.BOLD, 16f));
    	g.drawString("COMANDOS", 175, 430);

    	// Título do histórico
    	g.drawString("HISTORICO DA BATALHA", 600, 430);
    	
    	Graphics2D g2 = (Graphics2D) g.create();

    	if (spriteAtualJogador1 != null) {
    	    g2.drawImage(spriteAtualJogador1, posicaoXJogador1, 250, 128, 128, null);
    	}

    	if (spriteAtualJogador2 != null) {
    	    g2.drawImage(spriteAtualJogador2, posicaoXJogador2, 250, -128, 128, null);
    	}
    	
    	if (especialAtual != null) {
    	    g2.drawImage(especialAtual, posicaoXEspecial, posicaoYEspecial, 192, 192,null);
    	}
    	
    	// Barra de vida do jogador 1
    	g2.drawImage(obterQuadroVida(jogador1.getVida()),50, 30, 302, 24, null);

    	// Barra de vida do jogador 2
    	g2.drawImage(obterQuadroVida(jogador2.getVida()), 608, 30, 302, 24, null);
    	
    	// Nomes dos jogadores
    	g2.setColor(Color.WHITE);
    	g2.setFont(fonteMinecraft.deriveFont(Font.BOLD, 12f));

    	g2.drawString(jogador1.getNome(), 50, 20);
    	g2.drawString(jogador2.getNome(), 608, 20);

    	// Indicador de turno
    	g2.setFont(fonteMinecraft.deriveFont(Font.BOLD, 14f));

    	String textoTurno = "VEZ DE: " + batalha.getJogadorDaVez().getNome();

    	FontMetrics metricas = g2.getFontMetrics();
    	int larguraTexto = metricas.stringWidth(textoTurno);

    	g2.drawString(textoTurno,(960 - larguraTexto) / 2, 45);
    	
    	// Barra de energia do Jogador 1
    	g2.drawImage(obterQuadroEnergia(jogador1.getEnergia()), 50, 70, 116, 16, null);
    	
    	// Barra de energia do Jogador 2
    	g2.drawImage(obterQuadroEnergia(jogador2.getEnergia()), 916, 70, -116, 16, null);
		
    	if (batalhaFinalizada) {
    	    // Escurecer toda a tela
    	    g2.setColor(new Color(0, 0, 0, 180));
    	    g2.fillRect(0, 0, getWidth(), getHeight());

    	    Player vencedor = batalha.getVencedor();

    	    String mensagem = vencedor.getNome() + " VENCEU!";

    	    // Mensagem de vitória
    	    g2.setColor(Color.YELLOW);
    	    g2.setFont(fonteMinecraft.deriveFont(Font.BOLD, 28f));

    	    FontMetrics metricasVitoria = g2.getFontMetrics();

    	    int larguraMensagem = metricasVitoria.stringWidth(mensagem);

    	    g2.drawString(mensagem, (getWidth() - larguraMensagem) / 2, 240);
    	}
    	
		g2.dispose();
    }
    
    private void carregarFonteMinecraft() {
        try (InputStream recurso = getClass().getResourceAsStream("/font/minecraft_font.ttf")) {

            fonteMinecraft = Font.createFont(Font.TRUETYPE_FONT, recurso).deriveFont(16f);

        } catch (Exception e) {
            System.err.println("Erro ao carregar fonte Minecraft: " + e.getMessage());
            fonteMinecraft = new Font("Monospaced", Font.PLAIN, 16);
        }
    }
    

	private void configurarBotao(JButton botao) {
	    botao.setBackground(new Color(45, 75, 110));
	    botao.setForeground(Color.WHITE);
	    botao.setFont(fonteMinecraft.deriveFont(14f));
	    botao.setFocusPainted(false);
	    botao.setBorderPainted(false);
	}
	
	private void executarMovimento(Movimento movimento) {
	    if (batalhaFinalizada) {
	        return;
	    }
	    batalha.jogar(movimento);
	    atualizarHistorico();
	    verificarFimDaBatalha();
	    repaint();
	}
	
	private BufferedImage carregarSprite(String caminho) {
	    try {
	        return ImageIO.read(getClass().getResource(caminho));
	    } catch (IOException e) {
	        e.printStackTrace();
	        return null;
	    }
	}
	

	private void animarAtaque() {
	
		if (animando || batalhaFinalizada) {
		    return;
		}
	
	    animando = true;
	
	    botaoAtacar.setEnabled(false);
	    botaoDefender.setEnabled(false);
	    botaoEspecial.setEnabled(false);
	
	    Player jogadorDaVez = batalha.getJogadorDaVez();
	
	    int atacante;

	    if (jogadorDaVez == jogador1) {
	        atacante = 1;
	    } else {
	        atacante = 2;
	    }
	
	    boolean ataqueDistancia;
	
	    if (atacante == 1) {
	        ataqueDistancia = personagem1.getNome().equalsIgnoreCase("Angry");
	    } else {
	        ataqueDistancia = personagem2.getNome().equalsIgnoreCase("Angry");
	    }
	
	    int[] fase = {0};
	    int[] contador = {0};
	
	    timerAnimacao = new Timer(50, e -> {
	
	        // FASE 0: Aproximar-se do adversário
	        if (fase[0] == 0) {
	
	            if (!ataqueDistancia && contador[0] < 22) {
	
	                if (atacante == 1) {
	                    posicaoXJogador1 += 20;
	                } else {
	                    posicaoXJogador2 -= 20;
	                }
	
	                contador[0]++;
	
	            } else {
	
	            	if (atacante == 1) {
	            	    spriteAtualJogador1 = ataqueJogador1;
	            	} else {
	            	    spriteAtualJogador2 = ataqueJogador2;
	            	}
	
	                contador[0] = 0;
	                fase[0] = 1;
	            }
	        }
	
	        // FASE 1: Mostrar o ataque e aplicar o dano
	        else if (fase[0] == 1) {
	
	            contador[0]++;
	
	            if (contador[0] == 2) {
	
	            	batalha.jogar(new Ataque());
	            	atualizarHistorico();
	            	verificarFimDaBatalha();
	
	                if (atacante == 1) {
	                    spriteAtualJogador2 = danoJogador2;
	                } else {
	                    spriteAtualJogador1 = danoJogador1;
	                }
	            }
	
	            if (contador[0] >= 4) {
	                contador[0] = 0;
	                fase[0] = 2;
	            }
	        }
	
	        // FASE 2: Retornar à posição inicial
	        else if (fase[0] == 2) {
	
	            if (!ataqueDistancia && contador[0] < 22) {
	
	                if (atacante == 1) {
	                    posicaoXJogador1 -= 20;
	                } else {
	                    posicaoXJogador2 += 20;
	                }
	
	                contador[0]++;
	
	            } else {
	
	                spriteAtualJogador1 = spriteJogador1;
	                spriteAtualJogador2 = spriteJogador2;
	
	                posicaoXJogador1 = 170;
	                posicaoXJogador2 = 788;
	
	                timerAnimacao.stop();
	
	                animando = false;
	
	                if (!batalhaFinalizada) {
	                    botaoAtacar.setEnabled(true);
	                    botaoDefender.setEnabled(true);
	                    botaoEspecial.setEnabled(true);
	                }
	            }
	        }
	
	        repaint();
	    });
	
	    timerAnimacao.start();
	}
	
	private void animarEspecial() {

		if (animando || animandoEspecial || batalhaFinalizada) {
		    return;
		}

		Player jogadorDaVez = batalha.getJogadorDaVez();
		
			if (jogadorDaVez.getEnergia() < 50) {
			    batalha.jogar(new Especial());
			    atualizarHistorico();
			    repaint();
			    return;
		}

	    animando = true;
	    animandoEspecial = true;

	    botaoAtacar.setEnabled(false);
	    botaoDefender.setEnabled(false);
	    botaoEspecial.setEnabled(false);

	    int atacante;

	    if (jogadorDaVez == jogador1) {
	        atacante = 1;
	    } else {
	        atacante = 2;
	    }

	    // Escolher o objeto e posicioná-lo sobre o adversário
	    if (atacante == 1) {
	        especialAtual = especialJogador1;

	        // Adversário está à direita
	        posicaoXEspecial = posicaoXJogador2 - 192;

	        spriteAtualJogador2 = spriteJogador2;

	    } else {
	        especialAtual = especialJogador2;

	        // Adversário está à esquerda
	        posicaoXEspecial = posicaoXJogador1 - 32;

	        spriteAtualJogador1 = spriteJogador1;
	    }

	    posicaoYEspecial = -128;

	    int[] fase = {0};
	    int[] contador = {0};

	    timerAnimacao = new Timer(50, e -> {

	        // FASE 0: Objeto caindo
	        if (fase[0] == 0) {

	            posicaoYEspecial += 20;

	            if (posicaoYEspecial >= 190) {

	                posicaoYEspecial = 190;

	                batalha.jogar(new Especial());
	                atualizarHistorico();
	                verificarFimDaBatalha();

	                // Mostrar o sprite de dano
	                if (atacante == 1) {
	                    spriteAtualJogador2 = danoJogador2;
	                } else {
	                    spriteAtualJogador1 = danoJogador1;
	                }

	                fase[0] = 1;
	                contador[0] = 0;
	            }
	        }

	        // FASE 1: Manter o objeto sobre o adversário
	        else if (fase[0] == 1) {

	            contador[0]++;

	            if (contador[0] >= 20) {

	                especialAtual = null;

	                spriteAtualJogador1 = spriteJogador1;
	                spriteAtualJogador2 = spriteJogador2;

	                timerAnimacao.stop();

	                animando = false;
	                animandoEspecial = false;

	                if (!batalhaFinalizada) {
	                    botaoAtacar.setEnabled(true);
	                    botaoDefender.setEnabled(true);
	                    botaoEspecial.setEnabled(true);
	                }
	            }
	        }

	        repaint();
	    });

	    timerAnimacao.start();
	}
	
	private BufferedImage obterQuadroVida(int vida) {

	    int quadro = (100 - vida) / 10;

	    quadro = Math.max(0, Math.min(10, quadro));

	    return spritesheetVida.getSubimage(
	        0,
	        quadro * 24,
	        302,
	        24
	    );
	}
	
	private BufferedImage obterQuadroEnergia(int energia) {
	    int quadro = energia / 10;
	    quadro = Math.max(0, Math.min(5, quadro));

	    return spritesheetEnergia.getSubimage(
	        0, quadro * 16, 116, 16
	    );
	}
	
	private void atualizarHistorico() {

	    areaHistorico.setText("");

	    for (String mensagem : batalha.getHistorico()) {
	        areaHistorico.append(mensagem + "\n\n");
	    }

	    areaHistorico.setCaretPosition(
	        areaHistorico.getDocument().getLength()
	    );
	}
	
	private void verificarFimDaBatalha() {

	    Player vencedor = batalha.getVencedor();

	    if (vencedor != null && !batalhaFinalizada) {

	        batalhaFinalizada = true;
	        
	        areaHistorico.setBackground(new Color(15, 15, 15));
	        scrollHistorico.getViewport().setBackground(new Color(15, 15, 15));
	        
	        batalha.registrar(vencedor.getNome() + " venceu a batalha!");
	        batalha.registrarVitoria(vencedor);
	        atualizarHistorico();

	        botaoAtacar.setEnabled(false);
	        botaoDefender.setEnabled(false);
	        botaoEspecial.setEnabled(false);
	        botaoJogarNovamente.setVisible(true);
	        botaoSair.setVisible(true);

	        repaint();
	    }
	}
}

