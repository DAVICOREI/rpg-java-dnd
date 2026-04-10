public abstract class Personagem {
    String nome;
    int vida;
    int forca;
    int classeArmadura;
    int constituicao;
    int destreza;

    public Personagem(String nome, int forca, int destreza, int constituicao, int classeArmadura) {
        this.nome = nome;
        this.forca = forca;
        this.destreza = destreza;
        this.constituicao = constituicao;
        this.classeArmadura = classeArmadura;

        this.vida = 10 + calcularModificador(constituicao);
    }

    public int calcularModificador(int atributo) {
        return (int) Math.floor((atributo - 10) / 2.0);
    }

    public void receberDano(int dano) {
        this.vida -= dano;
        if (this.vida < 0) this.vida = 0;
        System.out.println(this.nome + " sofreu " + dano + " de dano e está com " + this.vida + " de vida.");
    }

    public abstract void atacar(Personagem alvo);
}