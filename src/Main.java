import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int codigoCidade, maiorIndiceCidade = 0, menorIndiceCidade = 0;
        int veiculos, acidentes;
        double maiorIndice = Double.MIN_VALUE, menorIndice = Double.MAX_VALUE;
        int somaVeiculos = 0, somaAcidentesMenos2000 = 0, contMenos2000 = 0;

        for (int i = 1; i <= 5; i++) {
            System.out.print("Código da cidade: ");
            codigoCidade = scanner.nextInt();

            System.out.print("Número de veículos de passeio: ");
            veiculos = scanner.nextInt();

            System.out.print("Número de acidentes de trânsito com vítimas: ");
            acidentes = scanner.nextInt();

            double indice = (double) acidentes / veiculos;

            if (indice > maiorIndice) {
                maiorIndice = indice;
                maiorIndiceCidade = codigoCidade;
            }
            if (indice < menorIndice) {
                menorIndice = indice;
                menorIndiceCidade = codigoCidade;
            }

            somaVeiculos += veiculos;

            if (veiculos < 2000) {
                somaAcidentesMenos2000 += acidentes;
                contMenos2000++;
            }
        }

        System.out.println("Cidade com maior índice de acidentes: " + maiorIndiceCidade + " (Índice: " + maiorIndice + ")");
        System.out.println("Cidade com menor índice de acidentes: " + menorIndiceCidade + " (Índice: " + menorIndice + ")");
        System.out.println("Média de veículos nas 5 cidades: " + (somaVeiculos / 5.0));

        if (contMenos2000 > 0) {
            System.out.println("Média de acidentes em cidades com menos de 2000 veículos: " + (somaAcidentesMenos2000 / (double) contMenos2000));
        } else {
            System.out.println("Não há cidades com menos de 2000 veículos.");
        }
    }
}
