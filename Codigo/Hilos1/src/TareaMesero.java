public class TareaMesero implements Runnable {
    private String mesa;

    public TareaMesero(String mesa) {
        this.mesa = mesa;
    }

    @Override
    public void run() {
        System.out.println("[MESERO] Tomando orden en la " + mesa);
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            System.out.println("Orden interrumpida");
        }
        System.out.println("[MESERO] Orden de la " + mesa + " enviada a la cocina");
    }

    public static void main(String[] args) {
        Thread mesero1 = new Thread(new TareaMesero("Mesa 1"));
        Thread mesero2 = new Thread(new TareaMesero("Mesa 2"));

        mesero1.start();
        mesero2.start();
    }
}