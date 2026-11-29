package view;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Rectangle;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;

import javax.imageio.ImageIO;
import javax.swing.JButton;
import javax.swing.JPanel;

import to.Player;
import javax.swing.JTextField;
import javax.swing.JLabel;

public class PainelSelecao extends JPanel {

    private Image[] imagensSelecao = new Image[4];
    private Image[] imagensPreview = new Image[4];

    private Personagem[] personagens = CadastroPersonagens.PERSONAGENS;

    private int personagemJogador1 = -1;
    private int personagemJogador2 = -1;

    private int jogadorAtual = 1;
    private int personagemEmFoco = -1;

    private JButton botaoIniciar;

    private Font fonteMinecraft;
    
    private JTextField campoNomeJogador1;
    private JTextField campoNomeJogador2;

    private Rectangle[] areasPersonagens = {
        new Rectangle(120, 420, 130, 130),
        new Rectangle(305, 420, 130, 130),
        new Rectangle(490, 420, 130, 130),
        new Rectangle(675, 420, 130, 130)
    };

    public PainelSelecao() {

        setLayout(null);
        setBackground(new Color(24, 43, 67));

        carregarImagens();
        carregarFonteMinecraft();
        
     // Nome do jogador 1
        JLabel labelNome1 = new JLabel("NOME DO JOGADOR 1:");
        labelNome1.setBounds(150, 260, 250, 25);
        labelNome1.setForeground(Color.WHITE);
        labelNome1.setFont(fonteMinecraft.deriveFont(12f));
        add(labelNome1);

        campoNomeJogador1 = new JTextField();
        campoNomeJogador1.setBounds(150, 280, 220, 30);
        add(campoNomeJogador1);

        // Nome do jogador 2
        JLabel labelNome2 = new JLabel("NOME DO JOGADOR 2:");
        labelNome2.setBounds(610, 260, 250, 25);
        labelNome2.setForeground(Color.WHITE);
        labelNome2.setFont(fonteMinecraft.deriveFont(12f));
        add(labelNome2);

        campoNomeJogador2 = new JTextField();
        campoNomeJogador2.setBounds(610, 280, 220, 30);
        add(campoNomeJogador2);

        botaoIniciar = new JButton("INICIAR BATALHA");
        botaoIniciar.setBounds(380, 556, 200, 40);
        botaoIniciar.setBackground(Color.YELLOW);
        botaoIniciar.setForeground(new Color(24, 43, 67));
        botaoIniciar.setFont(fonteMinecraft.deriveFont(14f));
        botaoIniciar.setEnabled(false);

        add(botaoIniciar);
        

        botaoIniciar.addActionListener(e -> {

            String nome1 = campoNomeJogador1.getText().trim();
            String nome2 = campoNomeJogador2.getText().trim();

            if (nome1.isEmpty() || nome2.isEmpty()) {
                javax.swing.JOptionPane.showMessageDialog(this, "Os dois jogadores precisam informar seus nomes!");
                return;
            }

            Personagem personagem1 = getPersonagemJogador1();
            Personagem personagem2 = getPersonagemJogador2();

            Player jogador1 = new Player(nome1);
            Player jogador2 = new Player(nome2);

            TelaBatalha tela = new TelaBatalha(jogador1, jogador2, personagem1, personagem2);

            	tela.setVisible(true);

            	// Fecha a tela de seleção atual
            	java.awt.Window janela = javax.swing.SwingUtilities.getWindowAncestor(this);

            	if (janela != null) {
            	    janela.dispose();
            	}

        });
        
        configurarEventosMouse();
    }

    private void carregarFonteMinecraft() {

        try (InputStream recurso = getClass().getResourceAsStream("/font/minecraft_font.ttf")) {

            if (recurso != null) {
                fonteMinecraft = Font.createFont(Font.TRUETYPE_FONT, recurso).deriveFont(Font.PLAIN, 16f);
                System.out.println("Fonte Minecraft carregada!");
            } else {
                System.out.println("Fonte Minecraft não encontrada!");
                fonteMinecraft = new Font("Monospaced", Font.PLAIN, 16);
            }
        } catch (Exception e) {
            System.out.println("Erro ao carregar a fonte Minecraft:");
            e.printStackTrace();
            fonteMinecraft = new Font("Monospaced", Font.PLAIN, 16);
        }
    }

    private void carregarImagens() {
        for (int i = 0; i < personagens.length; i++) {
            try {
                URL caminhoSelecao = getClass().getResource("/imagens/" + personagens[i].getImagemSelecao());
                URL caminhoPreview = getClass().getResource("/imagens/" + personagens[i].getImagemPreview());

                if (caminhoSelecao == null || caminhoPreview == null) {
                    System.out.println("Imagem não encontrada para o personagem " + i);
                    continue;
                }
                imagensSelecao[i] = ImageIO.read(caminhoSelecao);
                imagensPreview[i] = ImageIO.read(caminhoPreview);

            } catch (IOException e) {
                System.out.println("Erro ao carregar as imagens do personagem " + i);
                e.printStackTrace();
            }
        }
    }

    private void configurarEventosMouse() {

        MouseAdapter eventos = new MouseAdapter() {

            @Override
            public void mouseMoved(MouseEvent e) {
                personagemEmFoco = -1;

                if (jogadorAtual != 0) {
                    for (int i = 0; i < areasPersonagens.length; i++) {
                        if (areasPersonagens[i].contains(e.getPoint()) && !personagemJaEscolhido(i)) {
                            personagemEmFoco = i;
                            break;
                        }
                    }
                }
                repaint();
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                if (jogadorAtual == 0) {
                    return;
                }
                for (int i = 0; i < areasPersonagens.length; i++) {
                    if (areasPersonagens[i].contains(e.getPoint())) {
                        if (personagemJaEscolhido(i)) {
                            return;
                        }
                        if (jogadorAtual == 1) {
                            personagemJogador1 = i;
                            jogadorAtual = 2;
                        } else if (jogadorAtual == 2) {
                            personagemJogador2 = i;
                            jogadorAtual = 0;
                        }
                        personagemEmFoco = -1;
                        botaoIniciar.setEnabled(personagemJogador1 != -1 && personagemJogador2 != -1);
                        repaint();
                        break;
                    }
                }
            }
        };
        addMouseListener(eventos);
        addMouseMotionListener(eventos);
    }

    private boolean personagemJaEscolhido(int indice) {
        return indice == personagemJogador1 || indice == personagemJogador2;
    }
    
    private void desenharPreview(Graphics g, int personagemEscolhido, int x, int y, String jogador, int numeroJogador) {
        int personagemExibido = personagemEscolhido;

        // A prévia aparece no painel do jogador que está escolhendo
        if (jogadorAtual == numeroJogador && personagemEmFoco != -1) {
            personagemExibido = personagemEmFoco;
        }

        if (personagemExibido != -1 && imagensPreview[personagemExibido] != null) {
            Image imagem = imagensPreview[personagemExibido];

            // Jogador 2 fica virado para a esquerda
            if (numeroJogador == 2) {

                int largura = imagem.getWidth(this);
                int altura = imagem.getHeight(this);

                g.drawImage(imagem, x + largura, y, x, y + altura, 0, 0, largura, altura, this);                  
            } else {
                // Jogador 1 mantém a direção original
                g.drawImage(imagem, x, y, this);
            }
        } else {
            // Mensagem enquanto aguarda a seleção
            g.setColor(Color.LIGHT_GRAY);
            g.setFont(fonteMinecraft.deriveFont(14f));
            g.drawString(jogador, x + 65, y + 125);
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        // Título
        g.setColor(Color.WHITE);
        g.setFont(fonteMinecraft.deriveFont(28f));

        g.drawString("SELECAO DE PERSONAGENS", 280, 45);

     // Pré-visualização do Jogador 1
        desenharPreview(g, personagemJogador1, 150, 50, " ", 1);

        // Pré-visualização do Jogador 2
        desenharPreview(g, personagemJogador2, 610, 50, " ", 2);

        // Indicação do jogador que está escolhendo
        g.setColor(Color.YELLOW);
        g.setFont(fonteMinecraft.deriveFont(14f));

        if (jogadorAtual == 1) {
            g.drawString("JOGADOR 1: ESCOLHA SEU PERSONAGEM", 315, 355);
            
        } else if (jogadorAtual == 2) {
            g.drawString("JOGADOR 2: ESCOLHA SEU PERSONAGEM", 315, 355);

        } else {
            g.drawString("SELECAO CONCLUIDA!", 385, 355);
        }

        // Título da área de seleção
        g.setColor(Color.WHITE);
        g.setFont(fonteMinecraft.deriveFont(18f));

        g.drawString("PERSONAGENS DISPONIVEIS", 330, 395);

        // Desenho das quatro imagens de seleção
        for (int i = 0; i < personagens.length; i++) {
            Rectangle area = areasPersonagens[i];

            if (imagensSelecao[i] != null) {
                g.drawImage(imagensSelecao[i], area.x, area.y, this);
            }

            // Destaca o personagem quando o mouse está sobre ele
            if (personagemEmFoco == i) {
                g.setColor(Color.YELLOW);
                g.drawRect(area.x - 4,area.y - 4,area.width + 7,area.height + 7);
                g.drawRect(area.x - 2,area.y - 2,area.width + 3,area.height + 3);
            }

            // Indica que o personagem já foi escolhido
            if (personagemJaEscolhido(i)) {

                g.setColor(new Color(0, 0, 0, 130));
                g.fillRect(area.x, area.y, area.width, area.height);
                g.setColor(Color.WHITE);
                g.setFont(fonteMinecraft.deriveFont(14f));
                g.drawString("ESCOLHIDO", area.x + 22, area.y + 70);
            }
        }
    }
    
    public Personagem getPersonagemJogador1() {
        if (personagemJogador1 == -1) {
            return null;
        }
        return personagens[personagemJogador1];
    }

    public Personagem getPersonagemJogador2() {
        if (personagemJogador2 == -1) {
            return null;
        }
        return personagens[personagemJogador2];
    }
}

