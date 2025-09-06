import java.util.Scanner;

public class Atv_05 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] nomes = new String[3];

        //int i = i + 1; igual a i++

        //for(variavel controle; condição; incremento)

        for (int i = 0; i < 3; i++) {

            System.out.println("Informe o " + (i + 1) + "º nome: ");
            nomes[i] = sc.next();

        }

        System.out.println("Os nomes são: " + nomes[0] + ", " + nomes[1] + ", " + nomes[2]);

    }

}
