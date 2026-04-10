public class App {
    public static void main(String[] args) {

        Guerreiro heroi = new Guerreiro("Davi, o Rei");

        Guerreiro inimigo = new Guerreiro("Orc de Treino");

        System.out.println("⚔️ A BATALHA COMEÇA! ⚔️");

        heroi.atacar(inimigo);

        if (inimigo.vida > 0) {
            inimigo.atacar(heroi);
        } else {
            System.out.println("O inimigo foi derrotado!");
        }
    }
}