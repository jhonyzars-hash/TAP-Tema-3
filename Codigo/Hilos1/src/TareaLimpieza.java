public class TareaLimpieza extends Thread {
    private String area;

    public TareaLimpieza(String area) {
        this.area = area;
    }

    @Override
    public void run() {
        System.out.println("[LIMPIEZA] Limpiando el area: " + area);
        try {
            Thread.sleep(2500);
        } catch (InterruptedException e) {
            System.out.println("Limpieza interrumpida");
        }
        System.out.println("[✓] Area limpia: " + area);
    }

    public static void main(String[] args) {
        TareaLimpieza limpieza1 = new TareaLimpieza("Plancha de cocina");
        TareaLimpieza limpieza2 = new TareaLimpieza("Piso principal");

        limpieza1.start();
        limpieza2.start();

        try {
            limpieza1.join();
            limpieza2.join();
        } catch (InterruptedException e) {
            System.out.println("Espera interrumpida");
        }

        System.out.println("--- LA COCINA ESTA LISTA PARA CERRAR ---");
    }
}