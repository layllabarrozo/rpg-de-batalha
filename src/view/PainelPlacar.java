package view;

import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JScrollPane;
import javax.swing.JButton;
import javax.swing.SwingUtilities;

import java.awt.Graphics;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.io.InputStream;
import java.util.ArrayList;

import dao.Placar;

public class PainelPlacar extends JPanel {

    private Font fonteMinecraft;

    public PainelPlacar() {

        setLayout(null);
        carregarFonteMinecraft();

        JTextArea areaPlacar = new JTextArea();

        areaPlacar.setEditable(false);
        areaPlacar.setLineWrap(true);
        areaPlacar.setWrapStyleWord(true);

        areaPlacar.setBackground(new Color(15, 15, 15));
        areaPlacar.setForeground(Color.WHITE);
        areaPlacar.setFont(fonteMinecraft.deriveFont(14f));

        areaPlacar.setBorder(
            javax.swing.BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        // Acessa o DAO para carregar os registros
        Placar placar = new Placar();

        ArrayList<String> registros = placar.carregarPlacar();

        if (registros.isEmpty()) {

            areaPlacar.setText("Nenhuma vitoria registrada ainda.");

        } else {

            for (String registro : registros) {
                areaPlacar.append(registro + "\n\n");
            }
        }

        JScrollPane rolagem = new JScrollPane(areaPlacar);

        rolagem.setBounds(180, 180, 600, 300);

        add(rolagem);
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        g.setColor(new Color(24, 43, 67));
        g.fillRect(0, 0, getWidth(), getHeight());

        g.setColor(new Color(245, 215, 110));
        g.setFont(fonteMinecraft.deriveFont(Font.BOLD, 36f));

        String titulo = "PLACAR";

        FontMetrics metricas = g.getFontMetrics();

        int largura = metricas.stringWidth(titulo);

        g.drawString(
            titulo,
            (getWidth() - largura) / 2,
            120
        );
    }

    private void carregarFonteMinecraft() {

        try (InputStream recurso =
                getClass().getResourceAsStream("/font/minecraft_font.ttf")) {

            fonteMinecraft = Font.createFont(
                Font.TRUETYPE_FONT,
                recurso
            ).deriveFont(16f);

        } catch (Exception e) {

            System.err.println(
                "Erro ao carregar fonte Minecraft: " + e.getMessage()
            );

            fonteMinecraft = new Font(
                "Monospaced",
                Font.PLAIN,
                16
            );
        }
    }
}

