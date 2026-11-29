package view;

public class Personagem {

    private String nome;

    private String imagemSelecao;
    private String imagemPreview;

    private String spriteParado;
    private String spriteAtaque;
    private String spriteEspecial;
    private String spriteDano;

    public Personagem(String nome, String imagemSelecao, String imagemPreview, String spriteParado, String spriteAtaque, String spriteEspecial, String spriteDano) {
        this.nome = nome;
        this.imagemSelecao = imagemSelecao;
        this.imagemPreview = imagemPreview;
        this.spriteParado = spriteParado;
        this.spriteAtaque = spriteAtaque;
        this.spriteEspecial = spriteEspecial;
        this.spriteDano = spriteDano;
    }

    public String getNome() {
        return nome;
    }

    public String getImagemSelecao() {
        return imagemSelecao;
    }

    public String getImagemPreview() {
        return imagemPreview;
    }

    public String getSpriteParado() {
        return spriteParado;
    }

    public String getSpriteAtaque() {
        return spriteAtaque;
    }

    public String getSpriteEspecial() {
        return spriteEspecial;
    }

    public String getSpriteDano() {
        return spriteDano;
    }
}
