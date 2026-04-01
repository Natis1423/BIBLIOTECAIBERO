package bibliotecaibero;

import java.util.Scanner;

public class BibliotecaSimpleGUI {

    /*
     * ============================================================
     *                  ESTRUCTURA DE DATOS UTILIZADA
     * ============================================================
     *
     * En este programa se utilizan ARREGLOS (ARRAYS).
     *
     * En este caso se usan arreglos para:
     * - Guardar libros
     * - Guardar usuarios
     * - Relacionar qué usuario tiene prestado cada libro
     */

    // Cantidad máxima de registros permitidos en el sistema
    static final int MAX = 100;

    /*
     * ============================================================
     *                      ARREGLOS DE LIBROS
     * ============================================================
     *
     * Cada posición representa un libro.
     * Por ejemplo:
     * codigos[0], titulos[0], autores[0], disponibles[0]
     * corresponden al mismo libro.
     *
     * Esto significa que toda la información del libro se relaciona
     * por medio del mismo índice.
     */

    static String[] codigos = new String[MAX];      // Guarda el código del libro
    static String[] titulos = new String[MAX];      // Guarda el título del libro
    static String[] autores = new String[MAX];      // Guarda el autor del libro
    static boolean[] disponibles = new boolean[MAX]; // true = disponible, false = prestado

    /*
     * ============================================================
     *                     ARREGLOS DE USUARIOS
     * ============================================================
     *
     * Cada posición representa un usuario.
     * Por ejemplo:
     * idsUsuarios[0] y nombresUsuarios[0]
     * corresponden al mismo usuario.
     */

    static String[] idsUsuarios = new String[MAX];      // Documento o ID del usuario
    static String[] nombresUsuarios = new String[MAX];  // Nombre del usuario

    /*
     * ============================================================
     *                   ARREGLO DE PRÉSTAMOS
     * ============================================================
     *
     * Este arreglo se relaciona con los libros.
     * Cada posición guarda el nombre del usuario que tiene prestado
     * el libro ubicado en ese mismo índice.
     *
     * Ejemplo:
     * usuarioPrestamo[2] = "Carlos López"
     *
     * Significa que el libro almacenado en:
     * codigos[2], titulos[2], autores[2]
     * está prestado a "Carlos López".
     */

    static String[] usuarioPrestamo = new String[MAX];

    // Contadores para saber cuántos libros y usuarios han sido registrados
    static int totalLibros = 0;
    static int totalUsuarios = 0;

    public static void main(String[] args) {

        // Scanner permite leer datos ingresados por el usuario desde la terminal
        Scanner sc = new Scanner(System.in);

        // Variable para almacenar la opción del menú
        int opcion = -1;

        /*
         * El programa se mantiene en ejecución hasta que el usuario
         * seleccione la opción 0 (Salir).
         */
        do {
            mostrarMenu();

            /*
             * Validación de entrada:
             * Si el usuario escribe una letra o un valor no numérico,
             * el programa no se cae, sino que muestra un mensaje.
             */
            try {
                opcion = sc.nextInt();
                sc.nextLine(); // Limpia el salto de línea pendiente
            } catch (Exception e) {
                System.out.println("Por favor, ingrese una opción válida del menú.");
                sc.nextLine(); // Limpia el valor incorrecto ingresado
                continue;
            }

            /*
             * Dependiendo de la opción elegida, se llama al método
             * correspondiente.
             */
            switch (opcion) {
                case 1:
                    registrarLibro(sc);
                    break;
                case 2:
                    registrarUsuario(sc);
                    break;
                case 3:
                    buscarLibro(sc);
                    break;
                case 4:
                    prestarLibro(sc);
                    break;
                case 5:
                    devolverLibro(sc);
                    break;
                case 6:
                    mostrarLibros();
                    break;
                case 7:
                    mostrarUsuarios();
                    break;
                case 0:
                    System.out.println("Ha salido del sistema.");
                    break;
                default:
                    System.out.println("Opción inválida. Seleccione una opción del menú.");
            }

        } while (opcion != 0);

        // Se cierra el Scanner al finalizar el programa
        sc.close();
    }

    /*
     * ============================================================
     *                        MENÚ PRINCIPAL
     * ============================================================
     *
     * Este método solo muestra las opciones disponibles en pantalla.
     */
    public static void mostrarMenu() {
        System.out.println("\n======================================");
        System.out.println("      SISTEMA DE GESTIÓN DE BIBLIOTECA");
        System.out.println("======================================");
        System.out.println("1. Registrar libro");
        System.out.println("2. Registrar usuario");
        System.out.println("3. Buscar libro");
        System.out.println("4. Realizar préstamo");
        System.out.println("5. Registrar devolución");
        System.out.println("6. Mostrar libros");
        System.out.println("7. Mostrar usuarios");
        System.out.println("0. Salir");
        System.out.print("Ingrese una opción: ");
    }

    /*
     * ============================================================
     *                    REGISTRAR LIBRO
     * ============================================================
     *
     * Este método solicita al usuario:
     * - código
     * - título
     * - autor
     *
     * Luego guarda estos datos en los arreglos correspondientes.
     */
    public static void registrarLibro(Scanner sc) {
        System.out.println("\n--- REGISTRAR LIBRO ---");

        // Verifica si aún hay espacio en los arreglos
        if (totalLibros >= MAX) {
            System.out.println("No es posible registrar más libros.");
            return;
        }

        System.out.print("Por favor, ingrese el código del libro: ");
        String codigo = sc.nextLine().trim();

        // Valida que el código no esté vacío
        if (codigo.isEmpty()) {
            System.out.println("El código no puede estar vacío.");
            return;
        }

        // Valida que no exista otro libro con el mismo código
        if (codigoExiste(codigo)) {
            System.out.println("Ya existe un libro registrado con ese código.");
            return;
        }

        System.out.print("Por favor, ingrese el título del libro: ");
        String titulo = sc.nextLine().trim();

        if (titulo.isEmpty()) {
            System.out.println("El título no puede estar vacío.");
            return;
        }

        System.out.print("Por favor, ingrese el autor del libro: ");
        String autor = sc.nextLine().trim();

        if (autor.isEmpty()) {
            System.out.println("El autor no puede estar vacío.");
            return;
        }

        /*
         * Los datos se guardan en la posición totalLibros.
         * Como es un libro nuevo, también queda disponible.
         */
        codigos[totalLibros] = codigo;
        titulos[totalLibros] = titulo;
        autores[totalLibros] = autor;
        disponibles[totalLibros] = true;
        usuarioPrestamo[totalLibros] = "";

        // Se incrementa el contador de libros registrados
        totalLibros++;

        System.out.println("El libro fue registrado correctamente.");
    }

    /*
     * ============================================================
     *                  VERIFICAR CÓDIGO REPETIDO
     * ============================================================
     *
     * Recorre el arreglo de códigos de libros y verifica
     * si el código ingresado ya existe.
     */
    public static boolean codigoExiste(String codigo) {
        for (int i = 0; i < totalLibros; i++) {
            if (codigos[i].equalsIgnoreCase(codigo)) {
                return true;
            }
        }
        return false;
    }

    /*
     * ============================================================
     *                    REGISTRAR USUARIO
     * ============================================================
     *
     * Este método permite guardar usuarios en arreglos.
     * Se almacena:
     * - documento o ID
     * - nombre
     */
    public static void registrarUsuario(Scanner sc) {
        System.out.println("\n--- REGISTRAR USUARIO ---");

        if (totalUsuarios >= MAX) {
            System.out.println("No es posible registrar más usuarios.");
            return;
        }

        System.out.print("Por favor, ingrese el documento del usuario: ");
        String id = sc.nextLine().trim();

        if (id.isEmpty()) {
            System.out.println("El documento no puede estar vacío.");
            return;
        }

        if (usuarioExiste(id)) {
            System.out.println("Ya existe un usuario registrado con ese documento.");
            return;
        }

        System.out.print("Por favor, ingrese el nombre del usuario: ");
        String nombre = sc.nextLine().trim();

        if (nombre.isEmpty()) {
            System.out.println("El nombre no puede estar vacío.");
            return;
        }

        // Guardar usuario en los arreglos
        idsUsuarios[totalUsuarios] = id;
        nombresUsuarios[totalUsuarios] = nombre;

        totalUsuarios++;

        System.out.println("El usuario fue registrado correctamente.");
    }

    /*
     * Verifica si ya existe un usuario registrado con el documento ingresado.
     */
    public static boolean usuarioExiste(String id) {
        for (int i = 0; i < totalUsuarios; i++) {
            if (idsUsuarios[i].equalsIgnoreCase(id)) {
                return true;
            }
        }
        return false;
    }

    /*
     * Busca el nombre del usuario según su documento.
     * Si no existe, devuelve null.
     */
    public static String obtenerNombreUsuario(String id) {
        for (int i = 0; i < totalUsuarios; i++) {
            if (idsUsuarios[i].equalsIgnoreCase(id)) {
                return nombresUsuarios[i];
            }
        }
        return null;
    }

    /*
     * ============================================================
     *                       BUSCAR LIBRO
     * ============================================================
     *
     * Permite buscar un libro por:
     * - código
     * - título
     */
    public static void buscarLibro(Scanner sc) {
        System.out.println("\n--- BUSCAR LIBRO ---");

        if (totalLibros == 0) {
            System.out.println("No hay libros registrados en el sistema.");
            return;
        }

        System.out.print("Por favor, ingrese el código o el título del libro: ");
        String busqueda = sc.nextLine().trim();

        if (busqueda.isEmpty()) {
            System.out.println("Debe ingresar un valor para realizar la búsqueda.");
            return;
        }

        // Recorre todos los libros registrados
        for (int i = 0; i < totalLibros; i++) {
            if (codigos[i].equalsIgnoreCase(busqueda) ||
                titulos[i].equalsIgnoreCase(busqueda)) {

                System.out.println("\nLibro encontrado:");
                System.out.println("Código: " + codigos[i]);
                System.out.println("Título: " + titulos[i]);
                System.out.println("Autor: " + autores[i]);
                System.out.println("Disponible: " + (disponibles[i] ? "Sí" : "No"));

                /*
                 * Si el libro no está disponible, entonces se muestra
                 * el nombre del usuario que lo tiene prestado.
                 */
                if (!disponibles[i]) {
                    System.out.println("Prestado a: " + usuarioPrestamo[i]);
                }
                return;
            }
        }

        System.out.println("No se encontró ningún libro con la información ingresada.");
    }

    /*
     * ============================================================
     *                      REALIZAR PRÉSTAMO
     * ============================================================
     *
     * Para prestar un libro se pide:
     * - código del libro
     * - documento del usuario
     *
     * Luego se verifica:
     * - que el usuario exista
     * - que el libro exista
     * - que el libro esté disponible
     */
    public static void prestarLibro(Scanner sc) {
        System.out.println("\n--- REALIZAR PRÉSTAMO ---");

        if (totalLibros == 0) {
            System.out.println("No hay libros registrados en el sistema.");
            return;
        }

        if (totalUsuarios == 0) {
            System.out.println("No hay usuarios registrados. Debe registrar un usuario primero.");
            return;
        }

        System.out.print("Por favor, ingrese el código del libro: ");
        String codigo = sc.nextLine().trim();

        if (codigo.isEmpty()) {
            System.out.println("Debe ingresar un código de libro válido.");
            return;
        }

        System.out.print("Por favor, ingrese el documento del usuario: ");
        String id = sc.nextLine().trim();

        if (id.isEmpty()) {
            System.out.println("Debe ingresar un documento de usuario válido.");
            return;
        }

        // Busca el nombre del usuario a partir del documento
        String nombre = obtenerNombreUsuario(id);

        if (nombre == null) {
            System.out.println("El usuario no se encuentra registrado en el sistema.");
            return;
        }

        // Busca el libro por código
        for (int i = 0; i < totalLibros; i++) {
            if (codigos[i].equalsIgnoreCase(codigo)) {

                // Si está disponible, se registra el préstamo
                if (disponibles[i]) {
                    disponibles[i] = false;
                    usuarioPrestamo[i] = nombre;

                    System.out.println("El préstamo se registró correctamente.");
                    System.out.println("Libro prestado a: " + nombre);
                } else {
                    System.out.println("El libro ya está prestado.");
                    System.out.println("Actualmente está prestado a: " + usuarioPrestamo[i]);
                }
                return;
            }
        }

        System.out.println("No existe un libro registrado con ese código.");
    }

    /*
     * ============================================================
     *                    REGISTRAR DEVOLUCIÓN
     * ============================================================
     *
     * Para devolver un libro:
     * - se busca el libro por código
     * - se cambia su estado a disponible
     * - se limpia el nombre del usuario asociado al préstamo
     */
    public static void devolverLibro(Scanner sc) {
        System.out.println("\n--- REGISTRAR DEVOLUCIÓN ---");

        if (totalLibros == 0) {
            System.out.println("No hay libros registrados en el sistema.");
            return;
        }

        System.out.print("Por favor, ingrese el código del libro a devolver: ");
        String codigo = sc.nextLine().trim();

        if (codigo.isEmpty()) {
            System.out.println("Debe ingresar un código válido.");
            return;
        }

        for (int i = 0; i < totalLibros; i++) {
            if (codigos[i].equalsIgnoreCase(codigo)) {
                if (!disponibles[i]) {
                    disponibles[i] = true;
                    usuarioPrestamo[i] = "";

                    System.out.println("La devolución fue registrada correctamente.");
                } else {
                    System.out.println("El libro ya se encontraba disponible.");
                }
                return;
            }
        }

        System.out.println("No existe un libro registrado con ese código.");
    }

    /*
     * ============================================================
     *                     MOSTRAR LIBROS
     * ============================================================
     *
     * Recorre todos los libros y muestra su información.
     * Si un libro está prestado, también muestra a qué usuario.
     */
    public static void mostrarLibros() {
        System.out.println("\n--- LISTADO DE LIBROS REGISTRADOS ---");

        if (totalLibros == 0) {
            System.out.println("No hay libros registrados en el sistema.");
            return;
        }

        for (int i = 0; i < totalLibros; i++) {
            System.out.println("\nLibro #" + (i + 1));
            System.out.println("Código: " + codigos[i]);
            System.out.println("Título: " + titulos[i]);
            System.out.println("Autor: " + autores[i]);
            System.out.println("Disponible: " + (disponibles[i] ? "Sí" : "No"));

            if (!disponibles[i]) {
                System.out.println("Prestado a: " + usuarioPrestamo[i]);
            }
        }
    }

    /*
     * ============================================================
     *                    MOSTRAR USUARIOS
     * ============================================================
     *ah
     * Recorre el arreglo de usuarios y muestra todos los registrados.
     */
    public static void mostrarUsuarios() {
        System.out.println("\n--- LISTADO DE USUARIOS REGISTRADOS ---");

        if (totalUsuarios == 0) {
            System.out.println("No hay usuarios registrados en el sistema.");
            return;
        }

        for (int i = 0; i < totalUsuarios; i++) {
            System.out.println("\nUsuario #" + (i + 1));
            System.out.println("Documento: " + idsUsuarios[i]);
            System.out.println("Nombre: " + nombresUsuarios[i]);
        }
    }
}