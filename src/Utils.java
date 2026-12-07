public class Utils {

    public static void  imprimirLinhas(String[] dados, int[] tamanhos){

        for (int i = 0; i < dados.length; i++) {

            String espacos = "";
            int tamanhoColuna = tamanhos[i];
            int quantidadeEspacos = tamanhoColuna - dados[i].length();

            for (int j = 0; j < quantidadeEspacos; j++) {
                espacos += " ";
            }
            System.out.print(dados[i] + espacos + " | ");
        }
        System.out.println();
    }

    public static int maiorCodigo(String[][] matriz){

        int maiorCodigo = 0;

        for (int i = 0; i < matriz.length; i++) {
            int codigo = Integer.parseInt(matriz[i][0]);

            if(codigo > maiorCodigo){
                maiorCodigo = codigo;
            }
        }

        return maiorCodigo + 1;
    }

    public static boolean validarNumerico(String texto){

        for (int i = 0; i < texto.length(); i++) {
            if (texto.charAt(i) < '0' || texto.charAt(i) > '9') {
                return false;
            }
        }
        return true;
    }

    public static String[][] aumentarMatriz(String[][] matriz, int colunas) {
        String[][] novaMatriz = new String[matriz.length + 1][colunas];

        for (int i = 0; i < matriz.length; i++) {
            novaMatriz[i] = matriz[i];
        }

        return novaMatriz;
    }

    public static int localizarCodigo(String[][] matriz, String codigo){

        for (int i = 0; i < matriz.length; i++) {
            if(matriz[i][0] != null && matriz[i][0].equals(codigo)){
                return i;
            }
        }
        return -1;
    }
}
