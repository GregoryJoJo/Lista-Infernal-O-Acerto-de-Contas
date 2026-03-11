public class Questao79 {
    public static void main(String[] args) {
        String texto = "   O    ninja   nunca    desiste   ";
        
        String semInicio = texto.replaceAll("^\\s+", "");
        int espacosInicio = texto.length() - semInicio.length();
        
        String semFim = texto.replaceAll("\\s+$", "");
        int espacosFim = texto.length() - semFim.length();
        
        String miolo = texto.trim();
        int espacosInternosOriginais = miolo.length() - miolo.replace(" ", "").length();
        
        String textoLimpo = miolo.replaceAll("\\s+", " ");
        int espacosInternosNecessarios = textoLimpo.length() - textoLimpo.replace(" ", "").length();
        
        int extrasInternos = espacosInternosOriginais - espacosInternosNecessarios;
        int totalRemovido = espacosInicio + espacosFim + extrasInternos;
        
        System.out.println("Texto original: \"" + texto + "\"");
        System.out.println("Texto limpo: \"" + textoLimpo + "\"\n");
        
        System.out.println("Remoções:");
        System.out.println("- Espaços do início: " + espacosInicio);
        System.out.println("- Espaços do fim: " + espacosFim);
        System.out.println("- Espaços extras internos: " + extrasInternos);
        System.out.println("Total de espaços removidos: " + totalRemovido);
    }
}