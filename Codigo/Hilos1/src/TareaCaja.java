public class TareaCaja implements Runnable {
    private static int totalCaja = 0;

    private synchronized static void registrarVenta(int monto) {
        totalCaja += monto;
        System.out.println("[CAJA] Venta registrada: $" + monto + " | Total: $" + totalCaja);
    }

    @Override
    public void run() {
        for (int i = 0; i < 500; i++) {
            registrarVenta(1);
        }
    }

    public static void main(String[] args) {
        Thread caja1 = new Thread(new TareaCaja());
        Thread caja2 = new Thread(new TareaCaja());
        Thread caja3 = new Thread(new TareaCaja());
        Thread caja4 = new Thread(new TareaCaja());

        caja1.start();
        caja2.start();
        caja3.start();
        caja4.start();

        try {
            caja1.join();
            caja2.join();
            caja3.join();
            caja4.join();
        } catch (InterruptedException e) {
            System.out.println("Error en hilos");
        }

        System.out.println("--- CIERRE DE CAJA TOTAL: $" + totalCaja + " ---");
    }
}