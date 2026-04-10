public class Personagem {
    String nome;
    int vida;
    int forca;

    public Personagem(String nome, int vida, int forca) {
        this.nome = nome;
        this.vida = vida;
        this.forca = forca;
    }

    public void atacar(Personagem alvo) {
        System.out.println(this.nome + " atacou " + alvo.nome + "!");
        alvo.vida -= this.forca; 
        System.out.println(alvo.nome + " agora tem " + alvo.vida + " de vida.");
    }
}