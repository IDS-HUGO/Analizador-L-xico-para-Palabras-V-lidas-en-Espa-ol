import java.io.BufferedReader;
import java.io.FileReader;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Diccionario diccionario = new Diccionario();
        AnalizadorLexico analizador = new AnalizadorLexico(diccionario);

        int opcion;

        do {
            System.out.println("\n===== ANALIZADOR LÉXICO ESPAÑOL =====");
            System.out.println("1. Cargar diccionario");
            System.out.println("2. Analizar texto de archivo");
            System.out.println("3. Analizar texto manual");
            System.out.println("4. Salir");
            System.out.print("Opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {

                case 1:
                    diccionario.cargarDiccionario("diccionario_espanol.txt");
                    break;

                case 2:
                    String texto = leerArchivo("texto_entrada.txt");
                    if (texto != null) {
                        List<Token> tokens = analizador.analizarTexto(texto);
                        analizador.generarArchivoSalida(tokens, "tokens_salida.txt");
                    }
                    break;

                case 3:
                    System.out.println("Ingrese el texto:");
                    String entrada = scanner.nextLine();
                    List<Token> tokensManual = analizador.analizarTexto(entrada);
                    analizador.generarArchivoSalida(tokensManual, "tokens_salida_manual.txt");
                    break;

                case 4:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 4);
    }

    private static String leerArchivo(String ruta) {
        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
            StringBuilder sb = new StringBuilder();
            String linea;
            while ((linea = br.readLine()) != null) {
                sb.append(linea).append(" ");
            }
            return sb.toString();
        } catch (Exception e) {
            System.out.println("Error leyendo archivo: " + e.getMessage());
            return null;
        }
    }
}
