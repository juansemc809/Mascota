public class Mascota {

    private String nombre;
    private String especie;
    private int edad;
    private double peso;
    private boolean vacunado;

    // Constructor
    public Mascota(String nombre, String especie, int edad, double peso) {
        this.nombre = nombre;
        this.especie = especie;
        this.edad = edad;
        this.peso = peso;
        this.vacunado = false;
    }

    //Vacunar
    public void vacunar() {
        vacunado = true;
        System.out.println("La mascota ha sido vacunada.");
    }

    // Metodo alimentar
    public void alimentar(double cantidad) {
        if (cantidad > 0) {
            peso += cantidad;
            System.out.println("La mascota fue alimentada.");
        } else {
            System.out.println("No se permiten cantidades negativas.");
        }
    }

    // Cumplir años
    public void cumplirAños() {
        edad++;
        System.out.println("La mascota ha cumplido un año.");
    }

    // Mostrar información
    public void mostrarInformacion() {
        System.out.println("\n----- INFORMACIÓN DE LA MASCOTA -----");
        System.out.println("Nombre: " + nombre);
        System.out.println("Especie: " + especie);
        System.out.println("Edad: " + edad);
        System.out.println("Peso: " + peso);
        System.out.println("Vacunado: " + vacunado);
    }

    public String getnombre() {
    }
}