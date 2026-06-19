public class CamionDeReparto extends Transporte {

    private boolean tieneRefrigeracion;

    // Constructor
    public CamionDeReparto(String idTransporte,
                           double combustible,
                           double capacidadCarga,
                           boolean tieneRefrigeracion) {

        super(idTransporte, combustible, capacidadCarga);
        this.tieneRefrigeracion = tieneRefrigeracion;
    }

    // Getter
    public boolean isTieneRefrigeracion() {
        return tieneRefrigeracion;
    }

    // Setter
    public void setTieneRefrigeracion(boolean tieneRefrigeracion) {
        this.tieneRefrigeracion = tieneRefrigeracion;
    }

    // Sobrescritura del método viajar
    @Override
    public void viajar(int distancia) {

        double consumo;

        if (tieneRefrigeracion) {
            consumo = distancia / 5.0; // 2 unidades cada 10 km
        } else {
            consumo = distancia / 10.0; // normal
        }

        if (getCombustible() >= consumo) {

            setCombustible(getCombustible() - consumo);

            System.out.println("Viaje realizado por Camión de Reparto.");
            System.out.println("Combustible restante: " + getCombustible());

        } else {

            System.out.println("Combustible insuficiente.");
        }
    }
}