package academy.devdojo.maratonajava.javacore.modificadoresestatico.teste;

import academy.devdojo.maratonajava.javacore.modificadoresestatico.dominio.Jogador;

public class jogadorTest {
    public static void main(String[] args) {
        Jogador jogador1 = new Jogador("pele");
        Jogador jogador2 = new Jogador("alex");
        Jogador jogador3 = new Jogador("josue");

        Jogador [] jogadores = {jogador1, jogador2, jogador3};
        for(Jogador jogador : jogadores){
            jogador.imprime();
        }


    }
}
