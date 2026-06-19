public class BuqueCarga extends Transporte {

    private int cantidadContenedores;

    // Constructor
    public BuqueCarga(String idTransporte,
                      double combustible,
                      double capacidadCarga,
                      int cantidadContenedores) {

        super(idTransporte, combustible, capacidadCarga);
        this.cantidadContenedores = cantidadContenedores;
    }

    // Getter
    public int getCantidadContenedores() {
        return cantidadContenedores;
    }

    // Setter
    public void setCantidadContenedores(int cantidadContenedores) {
        this.cantidadContenedores = cantidadContenedores;
    }

    // Método propio
    public void atracarEnPuerto() {

        System.out.println(
            "El buque " + getIdTransporte()
            + " ha atracado y está listo para descarga."
        );
    }

    // Método solicitado
    public void mostrarDatos() {

        double costoViaje = cantidadContenedores * 100;

        System.out.println("=== DATOS DEL BUQUE ===");
        System.out.println("ID: " + getIdTransporte());
        System.out.println("Combustible: " + getCombustible());
        System.out.println("Capacidad de carga: " + getCapacidadCarga());
        System.out.println("Contenedores: " + cantidadContenedores);
        System.out.println("Costo del viaje: USD " + costoViaje);
    }
}