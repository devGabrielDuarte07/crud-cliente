import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class Contatos {
    public static String[][] menuContato(String[][] matrizContato, String[][] matrizCliente, Scanner input){
        int opcContato = 0;
        do {
            System.out.println("1 - Incluir contato");
            System.out.println("2 - Listar contatos ativos");
            System.out.println("3 - Listar contatos de um cliente");
            System.out.println("4 - Alterar contato");
            System.out.println("5 - Inativar contato");
            System.out.println("6 - Ativar contato");
            System.out.println("7 - Listar contatos inativos");
            System.out.println("0 - Voltar");

            while (true) {
                System.out.print("Escolha uma opção: ");

                if (input.hasNextInt()) {
                    opcContato = input.nextInt();
                    input.nextLine();
                    break;
                } else {
                    System.out.println("Entrada inválida! Digite um número");
                    input.nextLine();
                }
            }

            switch (opcContato){
                case 1:
                    matrizContato = incluirContato(matrizContato, matrizCliente, input);
                    break;
                case 2:
                    listarContatosPorStatus(matrizContato, matrizCliente, "ativo");
                    break;
                case 3:
                    listarContatoDeUmCliente(matrizContato, matrizCliente, input);
                    break;
                case 4:
                    alterarContato(matrizContato, matrizCliente, input);
                    break;
                case 5:
                    inativarContato(matrizContato, matrizCliente, input);
                    break;
                case 6:
                    ativarContato(matrizContato, matrizCliente, input);
                    break;
                case 7:
                    listarContatosPorStatus(matrizContato, matrizCliente, "inativo");
                    break;
                case 0:
                    break;
            }
        }while (opcContato != 0);

        return matrizContato;
    }

    private static String[][] incluirContato(String[][] matrizContatos, String[][] matrizCliente, Scanner input) {

        int posicaoCliente = selecionarCliente(matrizCliente, input);

        if (posicaoCliente == -1) {
            return matrizContatos;
        }

        String tipoContato = selecionarTipoContato(input);
        String valorContato = validarValorContato(input);
        int codigoContato = Utils.maiorCodigo(matrizContatos);
        matrizContatos = Utils.aumentarMatriz(matrizContatos, 5);
        int novaPosicao = matrizContatos.length - 1;

        matrizContatos[novaPosicao][0] = String.valueOf(codigoContato);
        matrizContatos[novaPosicao][1] = matrizCliente[posicaoCliente][0];
        matrizContatos[novaPosicao][2] = tipoContato;
        matrizContatos[novaPosicao][3] = valorContato;
        matrizContatos[novaPosicao][4] = "ATIVO";

        System.out.println("Contato cadastrado com sucesso!");

        return matrizContatos;
    }

    private static void listarContatosPorStatus(String[][] matrizContatos, String[][] matrizCliente, String status) {

        if (matrizContatos.length == 0) {
            System.out.println("Nenhum contato cadastrado.");
            return;
        }

        int[] tamanhos = {12, 12, 20, 15, 30, 10};

        imprimirCabecalhoContato(tamanhos);

        boolean encontrou = false;

        for (int i = 0; i < matrizContatos.length; i++) {

            if (status.equalsIgnoreCase(matrizContatos[i][4])) {

                String nomeCliente = "Nao encontrado";

                for (int j = 0; j < matrizCliente.length; j++) {

                    if (matrizContatos[i][1].equals(matrizCliente[j][0])) {
                        nomeCliente = matrizCliente[j][1];
                        break;
                    }
                }

                String[] linha = {
                        matrizContatos[i][0],
                        matrizContatos[i][1],
                        nomeCliente,
                        matrizContatos[i][2],
                        matrizContatos[i][3],
                        matrizContatos[i][4]
                };

                Utils.imprimirLinhas(linha, tamanhos);
                encontrou = true;
            }
        }

        if (!encontrou) {
            System.out.println("Nenhum contato " + status.toLowerCase() + " encontrado.");
        }
    }

    private static void listarContatoDeUmCliente(String[][] matrizContatos, String[][] matrizCliente, Scanner input) {

        System.out.print("Digite o código do cliente: ");
        String codigoCliente = input.nextLine();

        if (!Utils.validarNumerico(codigoCliente)) {
            System.out.println("Código inválido!");
            return;
        }

        int posicao = Utils.localizarCodigo(matrizCliente, codigoCliente);

        if (posicao == -1) {
            System.out.println("Cliente não encontrado!");
            return;
        }

        int[] tamanhos = {12, 12, 20, 15, 30, 10};

        imprimirCabecalhoContato(tamanhos);

        boolean encontrou = false;

        for (int i = 0; i < matrizContatos.length; i++) {

            if (matrizContatos[i][1].equals(codigoCliente)
                    && "ativo".equalsIgnoreCase(matrizContatos[i][4])) {

                String[] linha = {
                        matrizContatos[i][0],
                        matrizContatos[i][1],
                        matrizCliente[posicao][1],
                        matrizContatos[i][2],
                        matrizContatos[i][3],
                        matrizContatos[i][4]
                };

                Utils.imprimirLinhas(linha, tamanhos);
                encontrou = true;
            }
        }

        if (!encontrou) {
            System.out.println("Esse cliente não possui contatos ativos.");
        }
    }

    private static void alterarContato(String[][] matrizContatos,String[][] matrizCliente, Scanner input) {

        listarContatosPorStatus(matrizContatos, matrizCliente, "Ativo");

        while (true) {

            System.out.println("Digite o código do contato que deseja alterar (0 para voltar): ");
            String codigoStr = input.nextLine();

            if (codigoStr.equals("0")) {
                System.out.println("Operação cancelada.");
                break;
            }

            if (Utils.validarNumerico(codigoStr)) {

                int posicao = Utils.localizarCodigo(matrizContatos, codigoStr);

                if (posicao != -1 && "ativo".equalsIgnoreCase(matrizContatos[posicao][4])) {

                    System.out.println("O que deseja alterar?");
                    System.out.println("1 - Tipo");
                    System.out.println("2 - Valor");
                    int opcao;

                    while (true) {
                        System.out.print("Escolha uma opção: ");
                        String opcaoStr = input.nextLine();

                        if (Utils.validarNumerico(opcaoStr)) {
                            opcao = Integer.parseInt(opcaoStr);

                            if (opcao >= 1 && opcao <= 2) {
                                break;
                            }
                        }

                        System.out.println("Opção inválida! Digite 1 ou 2.");
                    }

                    switch (opcao) {
                        case 1:
                            alterarTipoContato(matrizContatos, posicao, input);
                            break;
                        case 2:
                            alterarValorContato(matrizContatos, posicao, input);
                            break;
                    }
                    break;
                } else {
                    System.out.println("Contato não encontrado ou está inativo.");
                }

            } else {
                System.out.println("Código inválido. Tente novamente!");
            }
        }
    }

    private static String[][] inativarContato(String[][] matrizContato, String[][] matrizClientes, Scanner input) {
        listarContatosPorStatus(matrizContato,matrizClientes, "ativo");

        while (true) {
            System.out.println("Digite o código do contato que deseja inativar(0 para voltar): ");

            String codigoStr = input.nextLine();

            if (codigoStr.equals("0")) {
                System.out.println("Operação cancelada.");
                break;
            }
            if (Utils.validarNumerico(codigoStr)) {

                int posicao = Utils.localizarCodigo(matrizContato, codigoStr);


                if (posicao != -1 && "ativo".equalsIgnoreCase(matrizContato[posicao][4])) {

                    for (int j = 0; j < 5; j++) {
                        System.out.print(matrizContato[posicao][j] + " | ");
                    }
                    System.out.println();
                    System.out.println("Confirma exclusão? (S/N)");
                    String confirmacao = input.nextLine();
                    if (confirmacao.equalsIgnoreCase("S")) {
                        int colunaStatus = matrizContato[posicao].length - 1;
                        matrizContato[posicao][colunaStatus] = "Inativo";
                        System.out.println("Contato inativado com sucesso");
                        break;
                    } else {
                        System.out.println("Operação cancelada");
                        break;
                    }
                } else {
                    System.out.println("Contato não encontrado ou já está inativo");
                }
            } else {
                System.out.println("Código inválido. tente novamente!");
            }
        }

        return matrizContato;
    }

    private static String[][] ativarContato(String[][] matrizContato, String[][] matrizClientes, Scanner input) {
        listarContatosPorStatus(matrizContato,matrizClientes, "inativo");

        while (true) {
            System.out.println("Digite o código do contato que deseja ativar(0 para voltar): ");

            String codigoStr = input.nextLine();

            if (codigoStr.equals("0")) {
                System.out.println("Operação cancelada.");
                break;
            }
            if (Utils.validarNumerico(codigoStr)) {

                int posicao = Utils.localizarCodigo(matrizContato, codigoStr);


                if (posicao != -1 && "inativo".equalsIgnoreCase(matrizContato[posicao][4])) {

                    for (int j = 0; j < 5; j++) {
                        System.out.print(matrizContato[posicao][j] + " | ");
                    }
                    System.out.println();
                    System.out.println("Confirma ativação? (S/N)");
                    String confirmacao = input.nextLine();
                    if (confirmacao.equalsIgnoreCase("S")) {
                        int colunaStatus = matrizContato[posicao].length - 1;
                        matrizContato[posicao][colunaStatus] = "Ativo";
                        System.out.println("Contato ativado com sucesso");
                        break;
                    } else {
                        System.out.println("Operação cancelada");
                        break;
                    }
                } else {
                    System.out.println("Contato não encontrado ou já está ativo");
                }
            } else {
                System.out.println("Código inválido. tente novamente!");
            }
        }

        return matrizContato;
    }

    public static String[][] carregarContatosCSV() {
        String arquivo = "contatos.csv";
        String[][] matrizContatos = new String[0][5];
        int contador = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(arquivo))) {
            String linha;
            boolean primeiraLinha = true;

            while ((linha = br.readLine()) != null) {
                // Pula o cabeçalho
                if (primeiraLinha) {
                    primeiraLinha = false;
                    continue;
                }

                // Divide a linha por vírgula
                String[] dados = linha.split(",");

                if (dados.length >= 5) {
                    // Aumenta a matriz em 1 linha
                    matrizContatos = Utils.aumentarMatriz(matrizContatos, 5);
                    int indice = matrizContatos.length - 1;

                    // Preenche a nova linha com os dados do CSV
                    matrizContatos[indice][0] = dados[0].trim(); // codigo_contato
                    matrizContatos[indice][1] = dados[1].trim(); // codigo_cliente
                    matrizContatos[indice][2] = dados[2].trim(); // tipo
                    matrizContatos[indice][3] = dados[3].trim(); // valor
                    matrizContatos[indice][4] = dados[4].trim().toUpperCase(); // status

                    contador++;
                }
            }

            System.out.println("✓ " + contador + " contatos foram carregados do arquivo.");

        } catch (IOException e) {
            System.out.println("\n✗ Erro ao ler arquivo " + arquivo + ": " + e.getMessage());
            System.out.println("Certifique-se de que o arquivo existe no diretório do projeto.");
        }

        return matrizContatos;
    }

    private static void imprimirCabecalhoContato(int[] tamanhos) {

        String[] cabecalho = {
                "COD_CONT", "COD_CLI", "NOME_CLIENTE", "TIPO", "VALOR", "STATUS"
        };

        Utils.imprimirLinhas(cabecalho, tamanhos);
    }

    private static int selecionarCliente(String[][] matrizCliente, Scanner input) {

        while (true) {
            System.out.print("Digite o código do cliente (0 para cancelar): ");
            String codigoCliente = input.nextLine();

            if (codigoCliente.equals("0")) {
                System.out.println("Operação cancelada.");
                return -1;
            }

            if (Utils.validarNumerico(codigoCliente)) {

                int posicao = Utils.localizarCodigo(matrizCliente, codigoCliente);

                if (posicao != -1 && "ativo".equalsIgnoreCase(matrizCliente[posicao][7])) {
                    System.out.println("Cliente selecionado: " + matrizCliente[posicao][1]);
                    return posicao;
                }

                System.out.println("Cliente não encontrado ou está inativo!");

            } else {
                System.out.println("Código inválido! Tente novamente.");
            }
        }
    }

    private static String selecionarTipoContato(Scanner input) {

        System.out.println("Selecione o tipo de contato:");
        System.out.println("1 - Telefone");
        System.out.println("2 - WhatsApp");
        System.out.println("3 - Email");
        System.out.println("4 - Instagram");
        System.out.println("5 - Site");
        System.out.println("6 - LinkedIn");
        System.out.println("7 - Outro");

        int opcao;

        while (true) {
            System.out.print("Escolha uma opção: ");
            String opcaoStr = input.nextLine();

            if (Utils.validarNumerico(opcaoStr)) {
                opcao = Integer.parseInt(opcaoStr);

                if (opcao >= 1 && opcao <= 7) {
                    break;
                }
            }

            System.out.println("Opção inválida! Digite de 1 a 7.");
        }

        switch (opcao) {
            case 1: return "Telefone";
            case 2: return "WhatsApp";
            case 3: return "Email";
            case 4: return "Instagram";
            case 5: return "Site";
            case 6: return "LinkedIn";
            case 7: return "Outro";
        }

        return "";
    }

    private static String validarValorContato(Scanner input) {

        System.out.print("Digite o valor do contato: ");
        String valor = input.nextLine();

        while (valor.trim().isEmpty()) {
            System.out.println("O valor não pode ficar vazio!");
            System.out.print("Digite o valor do contato: ");
            valor = input.nextLine();
        }

        return valor.trim();
    }

    private static void alterarTipoContato(String[][] matrizContatos, int posicao, Scanner input) {

        System.out.println("Selecione o novo tipo:");
        System.out.println("1 - Telefone");
        System.out.println("2 - WhatsApp");
        System.out.println("3 - Email");
        System.out.println("4 - Instagram");
        System.out.println("5 - Site");
        System.out.println("6 - LinkedIn");
        System.out.println("7 - Outro");

        int opcao;

        while (true) {
            System.out.print("Escolha uma opção: ");
            String opcaoStr = input.nextLine();

            if (Utils.validarNumerico(opcaoStr)) {
                opcao = Integer.parseInt(opcaoStr);

                if (opcao >= 1 && opcao <= 7) {
                    break;
                }
            }

            System.out.println("Opção inválida! Digite de 1 a 7.");
        }

        switch (opcao) {
            case 1:
                matrizContatos[posicao][2] = "Telefone";
                break;
            case 2:
                matrizContatos[posicao][2] = "WhatsApp";
                break;
            case 3:
                matrizContatos[posicao][2] = "Email";
                break;
            case 4:
                matrizContatos[posicao][2] = "Instagram";
                break;
            case 5:
                matrizContatos[posicao][2] = "Site";
                break;
            case 6:
                matrizContatos[posicao][2] = "LinkedIn";
                break;
            case 7:
                matrizContatos[posicao][2] = "Outro";
                break;
        }

        System.out.println("Tipo de contato alterado com sucesso!");
    }

    private static void alterarValorContato(String[][] matrizContatos, int posicao, Scanner input) {

        System.out.println("Tipo atual: " + matrizContatos[posicao][2]);
        System.out.println("Valor atual: " + matrizContatos[posicao][3]);

        System.out.print("Digite o novo valor: ");
        String novoValor = input.nextLine();

        while (novoValor.trim().isEmpty()) {
            System.out.println("O valor não pode ficar vazio!");
            System.out.print("Digite o novo valor: ");
            novoValor = input.nextLine();
        }

        matrizContatos[posicao][3] = novoValor.trim();

        System.out.println("Valor do contato alterado com sucesso!");
    }
}
