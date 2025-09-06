import java.util.Scanner;

public class Atv_04 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] numeros = new int[3];

        System.out.println("Informe o resultado do 1º numero: ");
        numeros[0] = sc.nextInt();

        System.out.println("Informe o resultado da 2º numero: ");
        numeros[1] = sc.nextInt();

        System.out.println("Informe o resultado da 3º numero: ");
        numeros[2] = sc.nextInt();

        System.out.println("\nResultado do 1º numero: " + numeros[0]);
        System.out.println("Resultado do 2º numero: " + numeros[1]);
        System.out.println("Resultado do 3º numero: " + numeros[2]);

        int soma = (numeros[0] + numeros[1] + numeros[2]) / 3;

        System.out.println("A média dos números é: " + soma);

    }

}
