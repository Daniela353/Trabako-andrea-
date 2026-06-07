public class Pedido {

    // ── Atributos ──────────────────────────────────────────────
    private static int contadorPedidos = 1000;

    private int numeroPedido;
    private String nombreEstudiante;
    private Producto producto;
    private String mensajePersonalizado;
    private String tipoTela;
    private int cantidad;
    private double total;

    // ── Constructor ────────────────────────────────────────────
    public Pedido(String nombreEstudiante,
                  Producto producto,
                  String mensajePersonalizado,
                  String tipoTela,
                  int cantidad) {

        contadorPedidos++;
        this.numeroPedido = contadorPedidos;
        this.nombreEstudiante = nombreEstudiante;
        this.producto = producto;
        this.mensajePersonalizado = mensajePersonalizado;
        this.tipoTela = tipoTela;
        this.cantidad = cantidad;
        this.total = producto.getPrecio() * cantidad;
    }

    // ── Getters ────────────────────────────────────────────────
    public int getNumeroPedido() {
        return numeroPedido;
    }

    public String getNombreEstudiante() {
        return nombreEstudiante;
    }

    public Producto getProducto() {
        return producto;
    }

    public String getMensajePersonalizado() {
        return mensajePersonalizado;
    }

    public String getTipoTela() {
        return tipoTela;
    }

    public int getCantidad() {
        return cantidad;
    }

    public double getTotal() {
        return total;
    }

    // ── Mostrar resumen del pedido ─────────────────────────────
    @Override
    public String toString() {
        return "\n===== RESUMEN DEL PEDIDO =====" +
                "\nPedido N°: ECO-" + numeroPedido +
                "\nEstudiante: " + nombreEstudiante +
                "\nProducto: " + producto.getNombre() +
                "\nMensaje: " + mensajePersonalizado +
                "\nTela: " + tipoTela +
                "\nCantidad: " + cantidad +
                "\nTotal: $" + total;
    }
}
