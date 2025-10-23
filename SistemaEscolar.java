import java.util.Scanner;

public class SistemaEscolar {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        double[] notas = new double[8];
        double somaPrimeiroSemestre = 0;
        double somaSegundoSemestre = 0;

        System.out.println("=== SISTEMA ESCOLAR ===");
        System.out.println("Digite as 8 notas anuais (de 0 a 10):");

        // Leitura das notas
        for (int i = 0; i < 8; i++) {
            System.out.print("Nota " + (i + 1) + ": ");
            notas[i] = entrada.nextDouble();
        }

        // Cálculo das médias semestrais
        for (int i = 0; i < 4; i++) {
            somaPrimeiroSemestre += notas[i];
        }

        for (int i = 4; i < 8; i++) {
            somaSegundoSemestre += notas[i];
        }

        double mediaPrimeiroSemestre = somaPrimeiroSemestre / 4;
        double mediaSegundoSemestre = somaSegundoSemestre / 4;
        double mediaFinal = (mediaPrimeiroSemestre + mediaSegundoSemestre) / 2;

        // Exibição dos resultados
        System.out.println("\n=== RESULTADOS ===");
        for (int i = 0; i < 8; i++) {
            System.out.printf("Nota %d (Bimestre %d): %.2f\n", i + 1, i + 1, notas[i]);
        }

        System.out.printf("\nMédia do 1º Semestre: %.2f\n", mediaPrimeiroSemestre);
        System.out.printf("Média do 2º Semestre: %.2f\n", mediaSegundoSemestre);
        System.out.printf("MÉDIA FINAL: %.2f\n", mediaFinal);

        if (mediaFinal >= 6) {
            System.out.println("Situação: APROVADO ✅");
        } else {
            System.out.println("Situação: REPROVADO ❌");
        }

        entrada.close();
    }
}
