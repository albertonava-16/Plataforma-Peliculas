package platzi.play;
import platzi.play.contenido.Pelicula;
import platzi.play.plataforma.Plataforma;
import platzi.play.plataforma.Usuario;
import platzi.play.util.ScannerUtils;

import java.time.LocalDate;


public class Main {
    public static final String NOMBRE_PLATAFORMA = "Platzi Play";
    public static final String VERSION = "1.0.0";
    public static final String AUTOR = "Platzi";
    public static final LocalDate FECHA_LANZAMIENTO = LocalDate.of(2017, 5, 25);

    public static void main(String[] args) {
        Plataforma plataforma = new Plataforma(NOMBRE_PLATAFORMA);
        System.out.println(NOMBRE_PLATAFORMA + " v" + VERSION +  "\nAutor: "+ AUTOR + " \nLanzamiento: " + FECHA_LANZAMIENTO);

        while (true) {
            int opcionElegida = ScannerUtils.capturarNumero("""
                    Ingrese una de las siguientes opciones:
                    1. Agregar contenido
                    2. Mostrar todo
                    3. Buscar por titulo
                    4. eliminar
                    5. Salir
                    """);

            System.out.println("Opción elegida: " + opcionElegida);

            if (opcionElegida == 5) {
                System.exit(0);
            }
        }

//        String nombre = ScannerUtils.capturarTexto("Nombre del contenido");
//        String genero = ScannerUtils.capturarTexto("Género del contenido");
//        int duracion = ScannerUtils.capturarNumero("Duración del contenido");
//        double calificacion = ScannerUtils.capturarDecimal("Calificación del contenido");
//
//        Pelicula pelicula = new Pelicula(nombre, duracion, genero, calificacion);
//        Pelicula pelicula1 = new Pelicula("FI The movie", 220, "Acción", 4.5);
//
//        plataforma.agregar(pelicula);
//        plataforma.agregar(pelicula1);
//        System.out.println("Número de elementos en la plataforma: " + plataforma.getContenido().size());
//        plataforma.eliminar(pelicula1);
//
//        plataforma.mostrarTitulos();
//
//        Usuario cliente = new Usuario("Alberto", "Alberto@gmail.com");
//        cliente.ver(pelicula);
    }
}
