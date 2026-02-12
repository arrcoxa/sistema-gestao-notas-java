package academy.devdojo.maratonajava.javacore.introducaoclasses.test;

import academy.devdojo.maratonajava.javacore.introducaoclasses.dominio.Carro;

public class CarroTest {
    public static void main(String[] args) {

        Carro carro = new Carro();
        carro.nome="Siena";
        carro.modelo="1.3 - fire";
        carro.ano=2001;

        Carro carro2 = new Carro();
        carro2.nome="sentra";
        carro2.modelo="o mais top";
        carro2.ano=2025;

        System.out.println("---------------");
        System.out.println(carro.nome+ ", "+carro.modelo+", "+carro.ano);
        System.out.println("---------------");
        System.out.println(carro2.nome+ ", "+carro2.modelo+", "+carro2.ano);

    }
}
