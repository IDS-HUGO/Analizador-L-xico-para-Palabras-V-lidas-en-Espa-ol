import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;

public class AnalizadorLexico {

    private Diccionario diccionario;

    // Expresiones regulares
    private final String ER_PALABRA = "^[a-záéíóúüñ]+$";
    private final String ER_PUNTUACION = "^[.,;:¿?¡!]$";
    private final String ER_DIGITO = "^[0-9]+$";

    public AnalizadorLexico(Diccionario diccionario) {
        this.diccionario = diccionario;
    }

    public List<Token> analizarTexto(String texto) {

        texto = texto.toLowerCase();
        List<String> lexemas = UtilidadesTexto.tokenizar(texto);
        List<Token> tokens = new ArrayList<>();

        for (String lexema : lexemas) {

            if (diccionario.contiene(lexema)) {
                tokens.add(new Token(TokenType.PALABRA_VALIDA_ESPANOL, lexema));
            } else if (lexema.matches(ER_PUNTUACION)) {
                tokens.add(new Token(TokenType.PUNTUACION, lexema));
            } else if (lexema.matches(ER_DIGITO)) {
                tokens.add(new Token(TokenType.DIGITO, lexema));
            } else if (lexema.matches(ER_PALABRA)) {
                tokens.add(new Token(TokenType.ERROR_ORTOGRAFICO, lexema));
            } else {
                tokens.add(new Token(TokenType.ERROR_ORTOGRAFICO, lexema));
            }
        }

        return tokens;
    }

    public void generarArchivoSalida(List<Token> tokens, String ruta) {
        try (FileWriter fw = new FileWriter(ruta)) {
            fw.write("Token\tLexema\n");

            for (Token t : tokens) {
                fw.write(t.getTipo() + "\t" + t.getLexema() + "\n");
            }

            System.out.println("Archivo generado: " + ruta);

        } catch (Exception e) {
            System.out.println("Error generando archivo: " + e.getMessage());
        }
    }
}
