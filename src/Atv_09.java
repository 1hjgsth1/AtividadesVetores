import java.util.Scanner;

public class Atv_09 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] modelos = new String[5];
        double[] consumo = new double[5];

        for (int i = 0; i < modelos.length; i++) {
            System.out.print("Digite o modelo do " + (i + 1) + "º carro: ");
            modelos[i] = sc.nextLine();

            System.out.print("Digite o consumo (km/l) do " + modelos[i] + ": ");
            consumo[i] = sc.nextDouble();
            sc.nextLine();
        }

        int indiceMaisEconomico = 0;
        for (int i = 1; i < consumo.length; i++) {
            if (consumo[i] > consumo[indiceMaisEconomico]) {
                indiceMaisEconomico = i;
            }
        }

        System.out.println("\nO carro mais econômico é: " + modelos[indiceMaisEconomico] +
                " com consumo de " + consumo[indiceMaisEconomico] + " km/l");

        System.out.println("\nConsumo de combustível para percorrer 1000 km:");
        for (int i = 0; i < modelos.length; i++) {
            double litrosNecessarios = 1000 / consumo[i];
            System.out.println(modelos[i] + " consome aproximadamente " +
                    String.format("%.2f", litrosNecessarios) + " litros");
        }

    }
}
