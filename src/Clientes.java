import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Locale;
import java.util.Scanner;

public class Clientes {

    public static String[][] menuCliente(String[][] matrizClientes, Scanner input){
        int opcCliente = 0;
        do {
            System.out.println("1 - Incluir cliente");
            System.out.println("2 - Listar clientes ativos");
            System.out.println("3 - Consultar cliente por código");
            System.out.println("4 - Alterar cliente");
            System.out.println("5 - Inativar cliente");
            System.out.println("6 - Ordenar por nome");
            System.out.println("7 - Listar clientes inativos");
            System.out.println("8 - Ativar cliente");
            System.out.println("0 - Voltar");

            while (true) {
                System.out.print("Escolha uma opção: ");

                if (input.hasNextInt()) {
                    opcCliente = input.nextInt();
                    input.nextLine();
                    break;
                } else {
                    System.out.println("Entrada inválida! Digite um número");
                    input.nextLine();
                }
            }
            switch (opcCliente){
                case 1:
                    matrizClientes = incluirCliente(matrizClientes, input);
                    break;
                case 2:
                    listarClientesAtivos(matrizClientes);
                    break;
                case 3:
                    consultarClienteCodigo(matrizClientes, input);
                    break;
                case 4:
                    alterarCliente(matrizClientes, input);
                    break;
                case 5:
                    matrizClientes = inativarCliente(matrizClientes, input);
                    break;
                case 6:
                    String[][] copia = copiarMatrizClientes(matrizClientes);
                    ordenarPorNome(copia);
                    listarClientesAtivos(copia);
                    break;
                case 7:
                    listarClientesInativos(matrizClientes);
                    break;
                case 8:
                    ativarCliente(matrizClientes, input);
                    break;
                case 0:
                    break;
            }
        }while (opcCliente != 0);

        return matrizClientes;
    }

    private static String[][] incluirCliente(String[][] matrizClientes, Scanner input) {


       int novoCodigo = Utils.maiorCodigo(matrizClientes);

        matrizClientes = aumentarMatrizClientes(matrizClientes);
        int novaLinha = matrizClientes.length - 1;

        matrizClientes[novaLinha][0] = String.valueOf(novoCodigo);

        String nome = validarNome(input);
        String cpf = validarCpfCnpj(matrizClientes, input);
        String dataNasc = validarDataNasc(input);
        String sexo = validarSexo(input);
        String cidade = validarCidade(input);
        String estado = validarEstado(input);
        String status = validarStatus(input);

        matrizClientes[novaLinha][1] = nome;
        matrizClientes[novaLinha][2] = cpf;
        matrizClientes[novaLinha][3] = dataNasc;
        matrizClientes[novaLinha][4] = sexo;
        matrizClientes[novaLinha][5] = cidade;
        matrizClientes[novaLinha][6] = estado;
        matrizClientes[novaLinha][7] = status;

        System.out.println("Cliente cadastrado com sucesso!");
        return matrizClientes;
    }

    private static void listarClientesAtivos(String[][] matrizClientes) {

        int[] tamanhos = {8, 30, 15, 15, 10, 20, 10, 10};

        imprimirCabecalhoCliente(tamanhos);

        for (int i = 0; i < matrizClientes.length; i++) {

            if("ativo".equalsIgnoreCase(matrizClientes[i][7])) {

                Utils.imprimirLinhas(matrizClientes[i], tamanhos);
            }
        }
    }

    private static void listarClientesInativos(String[][] matrizClientes) {


        int[] tamanhos = {8, 30, 15, 15, 10, 20, 10, 10};

        imprimirCabecalhoCliente(tamanhos);

        for (int i = 0; i < matrizClientes.length; i++) {

            if("inativo".equalsIgnoreCase(matrizClientes[i][7])) {

                Utils.imprimirLinhas(matrizClientes[i], tamanhos);
            }
        }
    }

    private static void consultarClienteCodigo(String[][] matrizClientes, Scanner input) {

        while (true) {
            System.out.println("Digite o código do cliente(0 para voltar): ");
            String codigoStr = input.nextLine();

            if (codigoStr.equals("0")) {
                System.out.println("Operação cancelada.");
                break;
            }

            if (Utils.validarNumerico(codigoStr)) {
                int posicao = localizarCliente(matrizClientes, codigoStr);

                if (posicao != -1) {
                    System.out.println("CODIGO | NOME | CPF/CNPJ | NASCIMENTO | SEXO | CIDADE | ESTADO | STATUS");

                    for (int j = 0; j < 8; j++) {
                        System.out.print(matrizClientes[posicao][j] + " | ");
                    }

                    System.out.println();
                    break;
                } else {
                    System.out.println("Cliente com código " + codigoStr + " não encontrado");
                }
            } else {
                System.out.println("Código inválido. tente novamente!");
            }
        }


    }

    private static void alterarCliente(String[][] matrizClientes, Scanner input) {

        listarClientesAtivos(matrizClientes);

        while (true) {
            System.out.println("Digite o código do cliente que deseja alterar (0 para voltar): ");

            String codigoStr = input.nextLine();

            if (codigoStr.equals("0")) {
                System.out.println("Operação cancelada.");
                break;
            }

            if (Utils.validarNumerico(codigoStr)) {

                int posicao = localizarCliente(matrizClientes, codigoStr);

                if (posicao != -1 && "ativo".equalsIgnoreCase(matrizClientes[posicao][7])) {

                    int[] tamanhos = {8, 30, 15, 15, 10, 20, 10, 10};

                    imprimirCabecalhoCliente(tamanhos);
                    Utils.imprimirLinhas(matrizClientes[posicao], tamanhos);

                    System.out.println();
                    System.out.println("Deseja alterar esse cliente? (S/N)");
                    String confirmacao = input.nextLine();

                    if (confirmacao.equalsIgnoreCase("S")) {

                        System.out.println("O que deseja alterar?");
                        System.out.println("1 - Nome");
                        System.out.println("2 - CPF/CNPJ");
                        System.out.println("3 - Data de nascimento");
                        System.out.println("4 - Sexo");
                        System.out.println("5 - Cidade");
                        System.out.println("6 - Estado");
                        System.out.println("7 - Status");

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

                            System.out.println("Opção inválida! Digite um número de 1 a 7.");
                        }

                        switch (opcao) {
                            case 1:
                                alterarCampoCliente(matrizClientes, posicao, 1, "nome", input);
                                break;
                            case 2:
                                alterarCampoCliente(matrizClientes, posicao, 2, "CPF/CNPJ", input);
                                break;
                            case 3:
                                alterarCampoCliente(matrizClientes, posicao, 3, "data de nascimento", input);
                                break;
                            case 4:
                                alterarCampoCliente(matrizClientes, posicao, 4, "sexo", input);
                                break;
                            case 5:
                                alterarCampoCliente(matrizClientes, posicao, 5, "cidade", input);
                                break;
                            case 6:
                                alterarCampoCliente(matrizClientes, posicao, 6, "estado", input);
                                break;
                            case 7:
                                alterarCampoCliente(matrizClientes, posicao, 7, "status", input);
                                break;
                        }

                        break;

                    } else {
                        System.out.println("Operação cancelada.");
                        break;
                    }

                } else {
                    System.out.println("Cliente não encontrado ou está inativo.");
                }

            } else {
                System.out.println("Código inválido. Tente novamente!");
            }
        }
    }

    private static String[][] inativarCliente(String[][] matrizClientes, Scanner input) {

        listarClientesAtivos(matrizClientes);

        while (true) {
            System.out.println("Digite o código do cliente que deseja excluir(0 para voltar): ");

            String codigoStr = input.nextLine();

            if (codigoStr.equals("0")) {
                System.out.println("Operação cancelada.");
                break;
            }
            if (Utils.validarNumerico(codigoStr)) {

                int posicao = localizarCliente(matrizClientes, codigoStr);


                if (posicao != -1 && "ativo".equalsIgnoreCase(matrizClientes[posicao][7])) {

                    for (int j = 0; j < 8; j++) {
                        System.out.print(matrizClientes[posicao][j] + " | ");
                    }
                    System.out.println();
                    System.out.println("Confirma exclusão? (S/N)");
                    String confirmacao = input.nextLine();
                    if (confirmacao.equalsIgnoreCase("S")) {
                        int colunaStatus = matrizClientes[posicao].length - 1;
                        matrizClientes[posicao][colunaStatus] = "Inativo";
                        System.out.println("Cliente inativado com sucesso");
                        break;
                    } else {
                        System.out.println("Operação cancelada");
                    }
                } else {
                    System.out.println("Cliente não encontrado ou já está inativo");
                }
            } else {
                System.out.println("Código inválido. tente novamente!");
            }
        }

        return matrizClientes;
    }

    private static String[][] ativarCliente(String[][] matrizClientes, Scanner input){
        listarClientesInativos(matrizClientes);

        while (true) {
            System.out.println("Digite o código do cliente que deseja ativar(0 para voltar): ");

            String codigoStr = input.nextLine();

            if (codigoStr.equals("0")) {
                System.out.println("Operação cancelada.");
                break;
            }
            if (Utils.validarNumerico(codigoStr)) {

                int posicao = localizarCliente(matrizClientes, codigoStr);


                if (posicao != -1 && "inativo".equalsIgnoreCase(matrizClientes[posicao][7])) {

                    for (int j = 0; j < 8; j++) {
                        System.out.print(matrizClientes[posicao][j] + " | ");
                    }
                    System.out.println();
                    System.out.println("Confirma ativação? (S/N)");
                    String confirmacao = input.nextLine();
                    if (confirmacao.equalsIgnoreCase("S")) {
                        int colunaStatus = matrizClientes[posicao].length - 1;
                        matrizClientes[posicao][colunaStatus] = "ativo";
                        System.out.println("Cliente ativado com sucesso");
                        break;
                    } else {
                        System.out.println("Operação cancelada");
                    }
                } else {
                    System.out.println("Cliente não encontrado ou já está ativo");
                }
            } else {
                System.out.println("Código inválido. tente novamente!");
            }
        }

        return matrizClientes;
    }

    private static void ordenarPorNome(String[][] matrizClientes) {

        for (int i = 0; i < matrizClientes.length - 1; i++) {

            for (int j = i + 1; j < matrizClientes.length; j++) {

                if(matrizClientes[i][1].compareToIgnoreCase(matrizClientes[j][1]) > 0){

                    String[] auxiliar = matrizClientes[i];
                    matrizClientes[i] = matrizClientes[j];
                    matrizClientes[j] = auxiliar;
                }
            }

        }
    }

    public static String[][] carregarClientesCSV() {
        String arquivo = "clientes.csv";
        String[][] matrizClientes = new String[0][8];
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

                if (dados.length >= 8) {
                    // Aumenta a matriz em 1 linha
                    matrizClientes = aumentarMatrizClientes(matrizClientes);
                    int indice = matrizClientes.length - 1;

                    // Preenche a nova linha com os dados do CSV
                    matrizClientes[indice][0] = dados[0].trim(); // codigo
                    matrizClientes[indice][1] = dados[1].trim(); // nome
                    matrizClientes[indice][2] = dados[2].trim(); // cpf_cnpj
                    matrizClientes[indice][3] = dados[3].trim(); // data_nascimento
                    matrizClientes[indice][4] = dados[4].trim(); // sexo
                    matrizClientes[indice][5] = dados[5].trim(); // cidade
                    matrizClientes[indice][6] = dados[6].trim(); // estado
                    matrizClientes[indice][7] = dados[7].trim().toUpperCase(); // status

                    contador++;
                }
            }

            System.out.println("✓ " + contador + " clientes foram carregados do arquivo.");

        } catch (IOException e) {
            System.out.println("\n✗ Erro ao ler arquivo " + arquivo + ": " + e.getMessage());
            System.out.println("Certifique-se de que o arquivo existe no diretório do projeto.");
        }

        return matrizClientes;
    }

    private static String[][] aumentarMatrizClientes(String[][] matriz) {
        String[][] novaMatriz = new String[matriz.length + 1][8];

        for (int i = 0; i < matriz.length; i++) {
            novaMatriz[i] = matriz[i];
        }

        return novaMatriz;
    }


    private static int localizarCliente(String[][] matrizClientes, String codigo){

        for (int i = 0; i < matrizClientes.length; i++) {
            if(matrizClientes[i][0] != null && matrizClientes[i][0].equals(codigo)){
                return i;
            }
        }
        return -1;
    }

    private static void alterarCampoCliente(String[][] matrizCliente, int posicao, int coluna, String campo, Scanner input){
        String novoValor;

        switch (coluna){
            case 1:
                novoValor = validarNome(input);
                break;
            case 2:
                novoValor = validarCpfCnpj(matrizCliente, input, posicao);
                break;
            case 3:
                novoValor = validarDataNasc(input);
                break;
            case 4:
                novoValor = validarSexo(input);
                break;
            case 5:
                novoValor = validarCidade(input);
                break;
            case 6:
                novoValor = validarEstado(input);
                break;
            case 7:
                novoValor = validarStatus(input);
                break;
            default:
                novoValor = input.nextLine();
                break;
        }

        matrizCliente[posicao][coluna] = novoValor;

        System.out.println(campo + " alterado com sucesso");
    }

    private static String validarNome(Scanner input){

        System.out.println("Digite o nome do cliente:");
        String nome;
        boolean validacaoCompleta = false;

        do {
            nome = input.nextLine();
            boolean possuiNumero = false;

            for (int i = 0; i < nome.length(); i++) {
                if (nome.charAt(i) >= '0' && nome.charAt(i) <= '9') {
                    possuiNumero = true;
                    break;
                }
            }

            if (possuiNumero) {
                System.out.println("O nome não pode conter números. Digite novamente:");
            } else if (nome.length() < 3) {
                System.out.println("O nome tem que ter pelo menos 3 caracteres. Digite novamente:");
            } else {
                validacaoCompleta = true;
            }
        } while (!validacaoCompleta);

        return nome;
    }

    // Adicionar cliente
    private static String validarCpfCnpj(String[][] matrizClientes, Scanner input){

        System.out.println("Digite o CPF/CNPJ: ");
        String cpf;
        boolean validacaoCompleta = false;

        do {
            cpf = input.nextLine();

            if(!Utils.validarNumerico(cpf)){
                System.out.println("Digite apenas números");

            } else {

                if (cpf.length() == 11 || cpf.length() == 14) {
                    // cpf

                    boolean cpfDuplicado = false;

                    for (int i = 0; i < matrizClientes.length; i++) {

                        if(matrizClientes[i][2] != null) {

                            if (matrizClientes[i][2].equalsIgnoreCase(cpf)) {
                                System.out.println("CPF/CNPJ já cadastrado.");
                                cpfDuplicado = true;
                                break;
                            }
                        }
                    }

                    if(!cpfDuplicado){
                        validacaoCompleta = true;
                    }

                } else {
                    System.out.println("Deve conter 11 ou 14 dígitos.");
                    validacaoCompleta = false;
                }
            }

        } while (!validacaoCompleta);

        return cpf;
    }

    // alterar cliente
    private static String validarCpfCnpj(String[][] matrizClientes, Scanner input, int posicao){

        System.out.println("Digite o CPF/CNPJ: ");
        String cpf;
        boolean validacaoCompleta = false;

        do {
            cpf = input.nextLine();

            if(!Utils.validarNumerico(cpf)){
                System.out.println("Digite apenas números");

            } else {

                if (cpf.length() == 11 || cpf.length() == 14) {
                    // cpf

                    boolean cpfDuplicado = false;

                    for (int i = 0; i < matrizClientes.length; i++) {

                        if(matrizClientes[i][2] != null && i != posicao) {

                            if (matrizClientes[i][2].equalsIgnoreCase(cpf)) {
                                System.out.println("CPF/CNPJ já cadastrado.");
                                cpfDuplicado = true;
                                break;
                            }
                        }
                    }

                    if(!cpfDuplicado){
                        validacaoCompleta = true;
                    }

                } else {
                    System.out.println("Deve conter 11 ou 14 dígitos.");
                    validacaoCompleta = false;
                }
            }

        } while (!validacaoCompleta);

        return cpf;
    }

    private static String validarDataNasc(Scanner input){


        String data;
        boolean validacaoCompleta = false;

        do {
            System.out.println("Digite a data de nascimento (DD/MM/AAAA): ");
            data = input.nextLine();

            if(data.length() == 10 && data.charAt(2) == '/' && data.charAt(5) == '/'){

                validacaoCompleta = true;

                for (int i = 0; i < data.length(); i++) {
                    if(i != 2 && i != 5){
                        if(data.charAt(i) < '0' || data.charAt(i) > '9'){
                            validacaoCompleta = false;
                            break;
                        }
                    }
                }

                if(!validacaoCompleta){
                    System.out.println("Digite uma data válida no formato DD/MM/AAAA");
                }
            }  else {
                System.out.println("Formato inválido. Use DD/MM/AAAA.");
            }

        } while (!validacaoCompleta);

        return data;
    }

    private static String validarSexo(Scanner input){
        String sexo;
        boolean validacaoCompleta = false;

        do {
            System.out.println("Digite o sexo (M/F): ");
            sexo = input.nextLine();

            if(sexo.equalsIgnoreCase("F") || sexo.equalsIgnoreCase("M")){
                validacaoCompleta = true;
            } else {
                System.out.println("Digite apenas M ou F.");
            }

        } while (!validacaoCompleta);

        return sexo;
    }

    private static String validarCidade(Scanner input){

        String cidade;
        boolean validacaoCompleta = false;

        do {
            System.out.println("Digite a cidade: ");
            cidade = input.nextLine();

            if(cidade.length() >= 2){
                validacaoCompleta = true;
            } else {
                System.out.println("Deve conter pelo menos 2 caracteres");
            }

        } while (!validacaoCompleta);

        return cidade;
    }

    private static String validarEstado(Scanner input){

        String estado;
        boolean validacaoCompleta = false;

        do {
            System.out.println("Digite o estado (UF): ");
            estado = input.nextLine();

            if(estado.length() == 2){
                validacaoCompleta = true;
            } else {
                System.out.println("Deve conter somente 2 caracteres");
            }

        } while (!validacaoCompleta);

        return estado;
    }

    private static String validarStatus(Scanner input){

        String status;
        boolean validacaoCompleta = false;

        do {
            System.out.println("Digite o status (A/I): ");
            status = input.nextLine();

            if(status.equalsIgnoreCase("A")){
                status = "ATIVO";
                validacaoCompleta = true;
            } else if(status.equalsIgnoreCase("I")){
                status = "INATIVO";
                validacaoCompleta = true;
            } else {
                System.out.println("Digite A - ATIVO\nI - INATIVO");
            }

        } while (!validacaoCompleta);

        return status;
    }

    private static String[][] copiarMatrizClientes(String[][] matrizClientes) {

        String[][] copia = new String[matrizClientes.length][matrizClientes[0].length];

        for (int i = 0; i < matrizClientes.length; i++) {
            for (int j = 0; j < matrizClientes[i].length; j++) {
                copia[i][j] = matrizClientes[i][j];
            }
        }

        return copia;
    }

    private static void imprimirCabecalhoCliente(int[] tamanhos){
        String[] cabecalho = {
                "CODIGO", "NOME", "CPF/CNPJ", "NASCIMENTO",
                "SEXO", "CIDADE", "ESTADO", "STATUS"
        };

        Utils.imprimirLinhas(cabecalho, tamanhos);
    }

}
