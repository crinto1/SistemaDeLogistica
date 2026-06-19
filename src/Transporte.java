public class Transporte {

    // Atributos privados
    private String idTransporte;
    private double combustible;
    private double capacidadCarga;

    // Constructor
    public Transporte(String idTransporte, double combustible, double capacidadCarga) {
        this.idTransporte = idTransporte;
        setCombustible(combustible);
        setCapacidadCarga(capacidadCarga);
    }

    // Getters
    public String getIdTransporte() {
        return idTransporte;
    }

    public double getCombustible() {
        return combustible;
    }

    public double getCapacidadCarga() {
        return capacidadCarga;
    }

    // Setters con lógica

    public void setCombustible(double nivel) {

        if (nivel < 0) {
            this.combustible = 0;
        }
        else if (nivel > 100) {
            this.combustible = 100;
        }
        else {
            this.combustible = nivel;
        }
    }

    public void setCapacidadCarga(double carga) {

        if (carga < 0) {
            System.out.println("Error: la capacidad de carga no puede ser negativa.");
        }
        else {
            this.capacidadCarga = carga;
        }
    }

    // Método viajar
    public void viajar(int distancia) {

        double consumo = distancia / 10.0;

        if (combustible >= consumo) {
            combustible -= consumo;
            System.out.println("Viaje realizado.");
            System.out.println("Combustible restante: " + combustible);
        }
        else {
            System.out.println("No hay suficiente combustible para realizar el viaje.");
        }
    }

    // Método para mostrar información
    public void mostrarInfo() {
        System.out.println("ID: " + idTransporte);
        System.out.println("Combustible: " + combustible);
        System.out.println("Capacidad de carga: " + capacidadCarga);
    }
}