import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        String[][] matrizClientes = new String[0][8];
        menuPrincipal(matrizClientes);

    }

    public static void menuPrincipal(String[][] matrizClientes){
        System.out.println("1 - Gerenciar clientes");
        System.out.println("2 - Gerenciar contatos");
        System.out.println("3 - Relatórios");
        System.out.println("0 - Sair");
        int opcMenu = 0;

        Scanner input = new Scanner(System.in);
        do {

            while (true) {
                System.out.print("Escolha uma opção: ");

                if (input.hasNextInt()) {
                    opcMenu = input.nextInt();
                    input.nextLine();
                    break;
                } else {
                    System.out.println("Entrada inválida! Digite um número");
                    input.nextLine();
                }
            }
            switch (opcMenu) {
                case 1:
                    matrizClientes = Clientes.carregarClientesCSV();
                    Clientes.menuCliente(matrizClientes, input);
                    break;
                case 2:
                    Contatos.menuContato();
                    break;
                case 3:
                    relatorio();
                    break;
                case 0:
                    System.out.println("Até mais...");
                    return;
                default:
                    System.out.println("Opção válida, tente novamente ");
                    menuPrincipal(matrizClientes);
            }
        } while (opcMenu != 0);
    }





    private static void relatorio() {
        System.out.println("relatio");
    }


}