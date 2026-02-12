package academy.devdojo.maratonajava.introducao;

public class Arrays {
    public static void main(String[] args) {
        int [] idades1 = {1,11,12,13,4};
        int [] idades = new int[5];
        idades[0] = 10;
        idades[1] = 11;
        idades[2] = 12;
        idades[3] = 13;
        idades[4] = 14;
        /*
        for(int i=0; i<idades1.length;i++){
            System.out.println(idades1[i]);

         */
        for (int num : idades){
            System.out.println(num);

        }
    }
}
