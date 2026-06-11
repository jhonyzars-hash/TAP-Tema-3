public class TareaCocina extends Thread {
    private String platillo;
    private int tiempoPreparacion;

    public TareaCocina(String platillo, int tiempoPreparacion) {
        this.platillo = platillo;
        this.tiempoPreparacion = tiempoPreparacion;
    }

    @Override
    public void run() {
        System.out.println("[COCINA] Empezando a preparar: " + platillo);
        try {
            Thread.sleep(tiempoPreparacion);
        } catch (InterruptedException e) {
            System.out.println("La preparación de " + platillo + " fue interrumpida.");
        }
        System.out.println("[✓ LISTO] El platillo '" + platillo + "' ha sido terminado.");
    }

    public static void main(String[] args) {
        System.out.println("--- INICIO DE LA JORNADA EN LA COCINA ---");

        TareaCocina tarea1 = new TareaCocina("Pizza Margarita", 3000);
        TareaCocina tarea2 = new TareaCocina("Sopa del Día", 1500);
        TareaCocina tarea3 = new TareaCocina("Corte de Carne", 4000);

        tarea1.start();
        tarea2.start();
        tarea3.start();

        System.out.println("--- El jefe de cocina está supervisando otras tareas ---");
    }
}