import java.util.ArrayList;
import java.util.List;

public class UtilidadesTexto {

    // separa palabras y puntuaciones
    public static List<String> tokenizar(String texto) {
        List<String> tokens = new ArrayList<>();

        // regex: palabra con ñ y acentos | dígitos | signos de puntuación
        String regex = "([a-záéíóúüñ]+|[0-9]+|[.,;:¿?¡!])";

        var matcher = java.util.regex.Pattern.compile(regex).matcher(texto);

        while (matcher.find()) {
            tokens.add(matcher.group());
        }
        return tokens;
    }
}
