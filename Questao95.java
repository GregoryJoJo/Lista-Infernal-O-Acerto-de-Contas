public class Questao95 {
    public static final int CODIGO_LOGIN = 1001;
    public static final int CODIGO_PERMISSAO = 1002;
    public static final int CODIGO_ARQUIVO = 1003;
    public static final int CODIGO_REDE = 1004;
    public static final int CODIGO_MEMORIA = 1005;

    public static final String MSG_LOGIN = "Usuário ou senha inválidos";
    public static final String MSG_PERMISSAO = "Acesso negado";
    public static final String MSG_ARQUIVO = "Arquivo não encontrado";
    public static final String MSG_REDE = "Falha na conexão";
    public static final String MSG_MEMORIA = "Memória insuficiente";

    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE CÓDIGOS DE ERRO ===\n");
        
        System.out.println("Constantes definidas:");
        System.out.println("ERRO_LOGIN = " + CODIGO_LOGIN + ": \"" + MSG_LOGIN + "\"");
        System.out.println("ERRO_PERMISSAO = " + CODIGO_PERMISSAO + ": \"" + MSG_PERMISSAO + "\"");
        System.out.println("ERRO_ARQUIVO = " + CODIGO_ARQUIVO + ": \"" + MSG_ARQUIVO + "\"");
        System.out.println("ERRO_REDE = " + CODIGO_REDE + ": \"" + MSG_REDE + "\"");
        System.out.println("ERRO_MEMORIA = " + CODIGO_MEMORIA + ": \"" + MSG_MEMORIA + "\"\n");

        System.out.println("Simulando erros:");
        dispararErro(CODIGO_LOGIN);
        dispararErro(CODIGO_ARQUIVO);
        dispararErro(CODIGO_REDE);

        System.out.println("\nTotal de tipos de erro: 5");
        System.out.println("Erros simulados: 3");
    }

    private static void dispararErro(int codigo) {
        String mensagem = "";
        
        switch (codigo) {
            case CODIGO_LOGIN: mensagem = MSG_LOGIN; break;
            case CODIGO_PERMISSAO: mensagem = MSG_PERMISSAO; break;
            case CODIGO_ARQUIVO: mensagem = MSG_ARQUIVO; break;
            case CODIGO_REDE: mensagem = MSG_REDE; break;
            case CODIGO_MEMORIA: mensagem = MSG_MEMORIA; break;
            default: mensagem = "Erro desconhecido"; break;
        }
        
        System.out.println("[ERRO " + codigo + "] " + mensagem);
    }
}