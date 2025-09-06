import java.util.Scanner;

public class Atv_08 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] A = new int[8];
        int[] B = new int[8];

        for (int i = 0; i < A.length; i++) {
            System.out.print("Digite o " + (i + 1) + "º número para o vetor A: ");
            A[i] = sc.nextInt();
        }

        for (int i = 0; i < B.length; i++) {
            B[i] = A[i] * 3;
        }

        System.out.println("\nElementos do vetor B (A[i] * 3):");
        for (int i = 0; i < B.length; i++) {
            System.out.println("B[" + i + "] = " + B[i]);
        }

    }
}
