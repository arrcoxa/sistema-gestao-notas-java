package academy.devdojo.maratonajava.introducao;

public class Switch {
    public static void main(String[] args) {
        int dia=7;
        switch(dia){
            case 1:
                System.out.println("DOMINGO-fds");
                break;
            case 2:
                System.out.println("SEGUNDA-util");
                break;
            case 3:
                System.out.println("TERÇA-util");
                break;
            case 4:
                System.out.println("QUARTA-util");
                break;
            case 5:
                System.out.println("QUINTA-util");
                break;
            case 6:
                System.out.println("SEXTA-util");
                break;
            case 7:
                System.out.println("SABADO-fds");
                break;
            default:
                System.out.println("digite apenas numeros de 1 até 7, voce digitou: "+dia);
                break;
        }
    }
}
