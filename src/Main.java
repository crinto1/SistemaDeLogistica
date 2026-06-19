import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        // ========================================
        // 1. INSTANCIACIÓN SEGURA
        // ========================================

        CamionDeReparto camion = new CamionDeReparto(
                "CAM001",
                100,
                5000,
                true
        );

        BuqueCarga buque = new BuqueCarga(
                "BUQ001",
                100,
                50000,
                50
        );

        System.out.println("=== OBJETOS CREADOS ===");
        camion.mostrarInfo();
        System.out.println();

        buque.mostrarInfo();
        System.out.println();


        // ========================================
        // 2. PRUEBA DE FUEGO (VALIDACIÓN)
        // ========================================

        System.out.println("=== PRUEBA DE VALIDACIÓN ===");

        camion.setCombustible(-20);

        System.out.println(
                "Combustible actual del camión: "
                        + camion.getCombustible()
        );

        camion.setCombustible(100);


        System.out.println();


        // ========================================
        // 3. POLIMORFISMO
        // ========================================

        System.out.println("=== DEMOSTRACIÓN DE POLIMORFISMO ===");

        ArrayList<Transporte> flota = new ArrayList<>();

        flota.add(camion);
        flota.add(buque);

        for (Transporte t : flota) {

            System.out.println(
                    "\nTransporte: "
                    + t.getIdTransporte()
            );

            t.viajar(100);

            System.out.println(
                    "Combustible restante: "
                    + t.getCombustible()
            );
        }

        System.out.println();

        // Método exclusivo del buque
        buque.atracarEnPuerto();

        System.out.println();

        buque.mostrarDatos();
    }
}