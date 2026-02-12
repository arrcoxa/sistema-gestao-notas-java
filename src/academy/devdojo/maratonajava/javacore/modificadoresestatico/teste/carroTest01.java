package academy.devdojo.maratonajava.javacore.modificadoresestatico.teste;

import academy.devdojo.maratonajava.javacore.modificadoresestatico.dominio.Carro;

public class carroTest01 {

    public static void main(String[] args) {
        Carro c1 = new Carro("BMW", 380);
        Carro c2 = new Carro("MERCEDES", 265);
        Carro c3 = new Carro("AUDI", 290);

        c1.imprime();
        c2.imprime();
        c3.imprime();
    }
}
