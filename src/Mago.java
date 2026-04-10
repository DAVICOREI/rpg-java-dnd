public class Mago extends Personagem {
    int mana = 10;

    public Mago(String nome) {
        super(nome, 8, 14, 12, 12);
    }

    @Override
    public void atacar(Personagem alvo) {
        if (mana >= 2) {
            System.out.println("\n🔥 " + this.nome + " lança uma Bola de Fogo!");
            int danoMágico = Dado.rolar(12);
            alvo.receberDano(danoMágico);
            mana -= 2;
        } else {
            System.out.println(this.nome + " está sem mana e tenta bater com o cajado!");
            alvo.receberDano(1);
        }
    }
}