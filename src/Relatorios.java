import java.util.Scanner;

public class Relatorios {
    public static void menuRelatorios(String[][] matrizClientes, String[][] matrizContatos, Scanner input) {

        int opcao;

        do {
            System.out.println("1 - Listar clientes e total de contatos por cliente");
            System.out.println("2 - Sumarização de dados");
            System.out.println("0 - Voltar");

            while (true) {
                System.out.print("Escolha uma opção: ");

                if (input.hasNextInt()) {
                    opcao = input.nextInt();
                    input.nextLine();
                    break;
                } else {
                    System.out.println("Entrada inválida! Digite um número.");
                    input.nextLine();
                }
            }

            switch (opcao) {
                case 1:
                    listarClientesEContatos(matrizClientes, matrizContatos);
                    break;

                case 2:
                    sumarizarDados(matrizClientes, matrizContatos);
                    break;

                case 0:
                    System.out.println("Voltando ao menu principal...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);
    }

    private static void listarClientesEContatos(String[][] matrizClientes, String[][] matrizContatos) {

        int totalClientes = 0;
        int totalContatos = 0;

        int[] tamanhos = {12, 30, 20};

        String[] cabecalho = {
                "CODIGO", "NOME CLIENTE", "TOTAL CONTATOS"
        };

        Utils.imprimirLinhas(cabecalho, tamanhos);

        for (int i = 0; i < matrizClientes.length; i++) {

            if ("ativo".equalsIgnoreCase(matrizClientes[i][7])) {

                int quantidadeContatos = 0;

                for (int j = 0; j < matrizContatos.length; j++) {

                    if (matrizClientes[i][0].equals(matrizContatos[j][1]) && "ativo".equalsIgnoreCase(matrizContatos[j][4])) {

                        quantidadeContatos++;
                    }
                }

                String[] linha = {
                        matrizClientes[i][0],
                        matrizClientes[i][1],
                        String.valueOf(quantidadeContatos)
                };

                Utils.imprimirLinhas(linha, tamanhos);

                totalClientes++;
                totalContatos += quantidadeContatos;
            }
        }

        System.out.println("-----------------------------------------------");
        System.out.println("Total de clientes ativos: " + totalClientes);
        System.out.println("Total de contatos ativos: " + totalContatos);
    }

    private static void sumarizarDados(String[][] matrizClientes, String[][] matrizContatos) {

        int totalClientes = 0;
        int totalContatos = 0;
        int clientesSemContato = 0;

        for (int i = 0; i < matrizClientes.length; i++) {

            if ("ativo".equalsIgnoreCase(matrizClientes[i][7])) {

                totalClientes++;

                int quantidadeContatos = 0;

                for (int j = 0; j < matrizContatos.length; j++) {

                    if (matrizClientes[i][0].equals(matrizContatos[j][1])
                            && "ativo".equalsIgnoreCase(matrizContatos[j][4])) {

                        quantidadeContatos++;
                        totalContatos++;
                    }
                }

                if (quantidadeContatos == 0) {
                    clientesSemContato++;
                }
            }
        }

        double mediaContatos = 0;

        if (totalClientes > 0) {
            mediaContatos = (double) totalContatos / totalClientes;
        }

        System.out.println("\n===== SUMARIZAÇÃO DE DADOS =====");
        System.out.println("Total de clientes ativos: " + totalClientes);
        System.out.println("Total de contatos ativos: " + totalContatos);
        System.out.printf("Média de contatos por cliente: %.2f%n", mediaContatos);
        System.out.println("Clientes ativos sem contato: " + clientesSemContato);
    }
}
