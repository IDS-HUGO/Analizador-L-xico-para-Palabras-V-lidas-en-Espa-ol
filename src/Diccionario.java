import java.io.BufferedReader;
import java.io.FileReader;
import java.util.HashSet;

public class Diccionario {

    private HashSet<String> palabrasValidas = new HashSet<>();

    public void cargarDiccionario(String ruta) {
        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                palabrasValidas.add(linea.trim().toLowerCase());
            }
            System.out.println("Diccionario cargado con " + palabrasValidas.size() + " palabras.");
        } catch (Exception e) {
            System.out.println("Error al cargar diccionario: " + e.getMessage());
        }
    }

    public boolean contiene(String palabra) {
        return palabrasValidas.contains(palabra);
    }
}
