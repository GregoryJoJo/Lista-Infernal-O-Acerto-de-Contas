public class Questao96 {
    public static final int MAX_TENTATIVAS_LOGIN = 3;
    public static final int TIMEOUT_SESSAO = 1800; 
    public static final int TAMANHO_MIN_SENHA = 8;
    public static final int MAX_USUARIOS_ONLINE = 100;

    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE CONFIGURAÇÃO ===\n");
        
        System.out.println("Configurações ativas:");
        System.out.println("MAX_TENTATIVAS_LOGIN = " + MAX_TENTATIVAS_LOGIN);
        System.out.println("TIMEOUT_SESSAO = " + TIMEOUT_SESSAO + " segundos (" + (TIMEOUT_SESSAO / 60) + " minutos)");
        System.out.println("TAMANHO_MIN_SENHA = " + TAMANHO_MIN_SENHA + " caracteres");
        System.out.println("MAX_USUARIOS_ONLINE = " + MAX_USUARIOS_ONLINE + "\n");

        System.out.println("Simulação de uso:");
        
        String senhaTeste = "minhasenha123";
        boolean senhaValida = senhaTeste.length() >= TAMANHO_MIN_SENHA;
        System.out.println((senhaValida ? "✓" : "✗") + " Senha \"" + senhaTeste + "\" (" + senhaTeste.length() + " chars) atende requisito mínimo (" + TAMANHO_MIN_SENHA + ")");

        int tentativas = 4;
        boolean loginBloqueado = tentativas > MAX_TENTATIVAS_LOGIN;
        System.out.println((!loginBloqueado ? "✓" : "✗") + " " + tentativas + " tentativas de login excedem limite (" + MAX_TENTATIVAS_LOGIN + ")");

        int usuariosAtuais = 85;
        boolean dentroDoLimite = usuariosAtuais <= MAX_USUARIOS_ONLINE;
        System.out.println((dentroDoLimite ? "✓" : "✗") + " " + usuariosAtuais + " usuários online dentro do limite (" + MAX_USUARIOS_ONLINE + ")");

        System.out.println("⚠ Sessão expira em " + TIMEOUT_SESSAO + " segundos\n");

        System.out.println("Status do sistema: OPERACIONAL");
    }
}