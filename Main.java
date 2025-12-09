import java.util.Scanner;

public class SistemaEscolar {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.println("====================================");
        System.out.println("        SISTEMA ESCOLAR 1.0");
        System.out.println("====================================");

        // Nome do aluno
        System.out.print("\nOlá! Para começar, qual é o nome do aluno? ");
        String nome = entrada.nextLine();

        double[] notas = new double[8];

        System.out.println("\nPerfeito, " + nome + "!");
        System.out.println("Agora vamos registrar as notas dos 4 bimestres.");
        System.out.println("Lembre-se: cada bimestre tem DUAS notas.");

        // Entrada das notas
        for (int i = 0; i < 8; i++) {
            System.out.print("Digite a nota " + (i + 1) + ": ");
            notas[i] = entrada.nextDouble();

            // Validação simples
            while (notas[i] < 0 || notas[i] > 10) {
                System.out.print("Valor inválido! Digite uma nota entre 0 e 10: ");
                notas[i] = entrada.nextDouble();
            }
        }

        // Cálculos das médias
        double media1 = (notas[0] + notas[1]) / 2;
        double media2 = (notas[2] + notas[3]) / 2;
        double media3 = (notas[4] + notas[5]) / 2;
        double media4 = (notas[6] + notas[7]) / 2;

        double semestre1 = (media1 + media2) / 2;
        double semestre2 = (media3 + media4) / 2;

        double mediaFinal = (semestre1 + semestre2) / 2;

        // Exibição dos resultados
        System.out.println("\n====================================");
        System.out.println("            BOLETIM FINAL");
        System.out.println("====================================");

        System.out.println("Aluno: " + nome);
        System.out.printf("1º Bimestre: %.2f%n", media1);
        System.out.printf("2º Bimestre: %.2f%n", media2);
        System.out.printf("3º Bimestre: %.2f%n", media3);
        System.out.printf("4º Bimestre: %.2f%n", media4);

        System.out.println("------------------------------------");
        System.out.printf("Média do 1º Semestre: %.2f%n", semestre1);
        System.out.printf("Média do 2º Semestre: %.2f%n", semestre2);
        System.out.printf("MÉDIA FINAL: %.2f%n", mediaFinal);

        System.out.print("Situação: ");

        // Situação do aluno
        if (mediaFinal >= 7) {
            System.out.println("APROVADO! 🎉");
        } else if (mediaFinal >= 5) {
            System.out.println("RECUPERAÇÃO! ⚠️");
        } else {
            System.out.println("REPROVADO. 📘");
        }

        System.out.println("====================================");
        System.out.println("Obrigado por utilizar o Sistema Escolar!");
        System.out.println("Tenha um ótimo dia!");
        
        entrada.close();
    }
}
