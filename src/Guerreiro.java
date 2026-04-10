public class Guerreiro extends Personagem {

    public Guerreiro(String nome) {
        super(nome, 16, 12, 14, 16);
    }

    @Override
    public void atacar(Personagem alvo) {
        int d20 = Dado.rolar(20);
        int modForca = calcularModificador(this.forca);
        int totalAtaque = d20 + modForca;

        System.out.println("\n⚔️ " + this.nome + " balança sua espada contra " + alvo.nome + "!");
        System.out.println("Rolagem: " + d20 + " + bônus " + modForca + " = " + totalAtaque);

        if (totalAtaque >= alvo.classeArmadura) {
            int dano = Dado.rolar(10) + modForca;
            alvo.receberDano(dano);
        } else {
            System.out.println("O golpe desviou na armadura!");
        }
    }
}