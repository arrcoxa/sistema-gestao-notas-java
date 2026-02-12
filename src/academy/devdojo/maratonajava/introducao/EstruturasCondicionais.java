package academy.devdojo.maratonajava.introducao;

public class EstruturasCondicionais {
    public static void main(String[] args) {
        int idade=18;

        if (idade<=15){
            System.out.println("Pessoa menor de idade "+idade);
        }else if (idade>=16 && idade<18){
                  System.out.println("Pessoa menor de idade, porem com direito a voto "+idade);
            }else{
                System.out.println("Pessoa maior de idade "+idade);

            }

        }
    }

