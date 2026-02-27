public class Main {
    public static void main(String[] args) {
        // Creamos el objeto de la clase PedirDatos
        PedirDatos pd = new PedirDatos();

        // 1. Datos que ya tenías
        String nombre = pd.pedirCadena("Escribe tu nombre");
        int edad = pd.pedirEntero("Escribe tu edad", 1, 100);

        // 2. USO DE LAS NUEVAS FUNCIONES
        // Guardamos el genero (char)
        char genero = pd.pedirChar("Ingresa tu genero (M/F)");

        // Guardamos si es mayor de edad o cualquier pregunta de Si/No (boolean)
        boolean esSocio = pd.pedirBoolean("¿Eres socio del club?");

        // 3. Impresión de resultados
        System.out.println("\n--- DATOS CAPTURADOS ---");
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Genero: " + genero);
        System.out.println("Socio: " + (esSocio ? "Activo" : "No es socio"));
    }
}
