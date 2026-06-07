import java.util.ArrayList;
import java.util.Scanner;


public class EcoMerch {

    // ── Constantes de decoración ───────────────────────────────
    private static final String LINEA_DOBLE  = "═══════════════════════════════════════════════════";
    private static final String LINEA_SIMPLE = "───────────────────────────────────────────────────";
    private static final String LINEA_PUNTEO = "· · · · · · · · · · · · · · · · · · · · · · · · ·";

    // ── Scanner compartido ─────────────────────────────────────
    private final Scanner scanner = new Scanner(System.in);

    // ── Catálogo de productos (con precio) ────────────────────
    private final Producto[] productos = {
            new Producto(1, "Camiseta EcoFit",   28_000),
            new Producto(2, "Bolso EcoBag",      35_000),
            new Producto(3, "Cartuchera EcoPack",18_000),
            new Producto(4, "Gorra EcoCap",      22_000),
            new Producto(5, "Bufanda EcoScarf",  15_000),
    };

    // ── Catálogo de telas recicladas ───────────────────────────
    private final String[] telas = {
            "Jean reciclado",
            "Algodón reciclado",
            "Tela mixta reciclada",
            "Lana re-tejida",
    };

   /// Tela///
   private final String[] Tela = {
           "Jean reciclado",
           "Algodón reciclado",
           "Tela mixta reciclada",
           "Lana re-tejida",
   };

    // ── Historial de la sesión ─────────────────────────────────
    private final ArrayList<Pedido> historialPedidos = new ArrayList<>();

    // ══════════════════════════════════════════════════════════
    //  MÉTODO PRINCIPAL — inicia la app
    // ══════════════════════════════════════════════════════════
    public void iniciar() {
        mostrarBienvenida();

        boolean continuarSesion = true;

        while (continuarSesion) {
            // ── PASO 1: Elegir producto ────────────────────────
            Producto productoElegido = elegirProducto();

            // ── PASO 2: Nombre del estudiante ──────────────────
            String nombre = leerNombre();

            // ── PASO 3: Mensaje personalizado ──────────────────
            String mensaje = leerMensaje();

            // ── PASO 4: Tipo de tela reciclada ─────────────────
            String tela = elegirTela();

            // ── PASO 5: Cantidad ───────────────────────────────
            int cantidad = leerCantidad();

            // ── Crear objeto pedido ────────────────────────────
            Pedido pedido = new Pedido(nombre, productoElegido, mensaje, tela, cantidad);

            // ── Mostrar resumen y confirmar ────────────────────
            boolean confirmado = mostrarResumenYConfirmar(pedido);

            if (confirmado) {
                historialPedidos.add(pedido);
                mostrarConfirmacion(pedido);
            } else {
                mostrarCancelacion();
            }

            // ── ¿Otro pedido? ──────────────────────────────────
            continuarSesion = preguntarOtroPedido();
        }

        // ── Resumen final de la sesión ─────────────────────────
        if (!historialPedidos.isEmpty()) {
            mostrarHistorial();
        }

        mostrarDespedida();
        scanner.close();
    }

    // ══════════════════════════════════════════════════════════
    //  PASO 0 — BIENVENIDA
    // ══════════════════════════════════════════════════════════
    private void mostrarBienvenida() {
        limpiarConsola();
        System.out.println();
        System.out.println("  " + LINEA_DOBLE);
        System.out.println("  ╔═══════════════════════════════════════════════╗");
        System.out.println("  ║                                               ║");
        System.out.println("  ║      🌿  E C O M E R C H   🌿                ║");
        System.out.println("  ║      Merch Universitario Sostenible           ║");
        System.out.println("  ║      ♻  Hecho con retazos reciclados          ║");
        System.out.println("  ║                                               ║");
        System.out.println("  ╚═══════════════════════════════════════════════╝");
        System.out.println("  " + LINEA_DOBLE);
        System.out.println();
        System.out.println("  Bienvenido/a a EcoMerch.");
        System.out.println("  Personaliza tu merch universitario con telas");
        System.out.println("  recicladas y reduce el desperdicio textil.");
        System.out.println();
        pausar("  Presiona ENTER para comenzar tu pedido...");
    }

    // ══════════════════════════════════════════════════════════
    //  PASO 1 — ELEGIR PRODUCTO
    // ══════════════════════════════════════════════════════════
    private Producto elegirProducto() {
        Producto seleccionado = null;

        while (seleccionado == null) {
            limpiarConsola();
            System.out.println();
            System.out.println("  " + LINEA_DOBLE);
            System.out.println("  PASO 1 DE 5 — Elige tu producto");
            System.out.println("  " + LINEA_SIMPLE);
            System.out.println();
            System.out.println("  #    PRODUCTO               PRECIO");
            System.out.println("  " + LINEA_PUNTEO);

            for (Producto p : productos) {
                System.out.println(p.toString());
            }

            System.out.println();
            System.out.print("  Ingresa el número del producto [1-" + productos.length + "]: ");

            String entrada = scanner.nextLine().trim();

            // Validar que sea número
            if (!esNumeroEntero(entrada)) {
                mostrarError("Debes ingresar un número entre 1 y " + productos.length + ".");
                continue;
            }

            int opcion = Integer.parseInt(entrada);

            // Validar rango
            if (opcion < 1 || opcion > productos.length) {
                mostrarError("Opción inválida. Elige un número entre 1 y " + productos.length + ".");
                continue;
            }

            seleccionado = productos[opcion - 1];
            System.out.println();
            System.out.println("  ✔  Producto seleccionado: " + seleccionado.getNombre());
        }

        return seleccionado;
    }

    // ══════════════════════════════════════════════════════════
    //  PASO 2 — NOMBRE DEL ESTUDIANTE
    // ══════════════════════════════════════════════════════════
    private String leerNombre() {
        String nombre = "";

        while (nombre.isEmpty()) {
            System.out.println();
            System.out.println("  " + LINEA_SIMPLE);
            System.out.println("  PASO 2 DE 5 — Nombre del estudiante");
            System.out.println("  " + LINEA_SIMPLE);
            System.out.print("  Ingresa tu nombre completo: ");

            nombre = scanner.nextLine().trim();

            if (nombre.isEmpty()) {
                mostrarError("El nombre no puede estar vacío.");
            } else if (nombre.length() < 3) {
                mostrarError("El nombre debe tener al menos 3 caracteres.");
                nombre = "";
            }
        }

        System.out.println("  ✔  Nombre registrado: " + nombre);
        return nombre;
    }

    // ══════════════════════════════════════════════════════════
    //  PASO 3 — MENSAJE PERSONALIZADO
    // ══════════════════════════════════════════════════════════
    private String leerMensaje() {
        System.out.println();
        System.out.println("  " + LINEA_SIMPLE);
        System.out.println("  PASO 3 DE 5 — Mensaje personalizado");
        System.out.println("  " + LINEA_SIMPLE);
        System.out.println("  Ejemplos: \"Generación Sostenible 2024\" · \"Code & Nature\"");
        System.out.println("  (Máximo 50 caracteres. Deja en blanco para omitir)");
        System.out.print("  Tu mensaje: ");

        String mensaje = scanner.nextLine().trim();

        // Truncar si excede el límite
        if (mensaje.length() > 50) {
            mensaje = mensaje.substring(0, 50);
            System.out.println("  ⚠  Mensaje truncado a 50 caracteres: " + mensaje);
        }

        if (mensaje.isEmpty()) {
            mensaje = "(Sin mensaje personalizado)";
            System.out.println("  ✔  Sin mensaje personalizado.");
        } else {
            System.out.println("  ✔  Mensaje registrado: \"" + mensaje + "\"");
        }

        return mensaje;
    }

    // ══════════════════════════════════════════════════════════
    //  PASO 4 — TIPO DE TELA RECICLADA
    // ══════════════════════════════════════════════════════════
    private String elegirTela() {
        String telaElegida = null;

        while (telaElegida == null) {
            System.out.println();
            System.out.println("  " + LINEA_SIMPLE);
            System.out.println("  PASO 4 DE 5 — Tipo de tela reciclada");
            System.out.println("  " + LINEA_SIMPLE);
            System.out.println();

            for (int i = 0; i < telas.length; i++) {
                System.out.printf("  %d. %s%n", (i + 1), telas[i]);
            }

            System.out.println();
            System.out.print("  Elige el tipo de tela [1-" + telas.length + "]: ");

            String entrada = scanner.nextLine().trim();

            if (!esNumeroEntero(entrada)) {
                mostrarError("Debes ingresar un número entre 1 y " + telas.length + ".");
                continue;
            }

            int opcion = Integer.parseInt(entrada);

            if (opcion < 1 || opcion > telas.length) {
                mostrarError("Opción inválida. Elige entre 1 y " + telas.length + ".");
                continue;
            }

            telaElegida = telas[opcion - 1];
            System.out.println("  ✔  Tela seleccionada: " + telaElegida);
        }

        return telaElegida;
    }

    // ══════════════════════════════════════════════════════════
    //  PASO 5 — CANTIDAD
    // ══════════════════════════════════════════════════════════
    private int leerCantidad() {
        int cantidad = 0;

        while (cantidad < 1) {
            System.out.println();
            System.out.println("  " + LINEA_SIMPLE);
            System.out.println("  PASO 5 DE 5 — Cantidad");
            System.out.println("  " + LINEA_SIMPLE);
            System.out.print("  ¿Cuántas unidades deseas pedir? [1-20]: ");

            String entrada = scanner.nextLine().trim();

            if (!esNumeroEntero(entrada)) {
                mostrarError("Debes ingresar un número entero mayor a 0.");
                continue;
            }

            cantidad = Integer.parseInt(entrada);

            if (cantidad < 1) {
                mostrarError("La cantidad mínima es 1 unidad.");
                cantidad = 0;
            } else if (cantidad > 20) {
                mostrarError("La cantidad máxima por pedido es 20 unidades.");
                cantidad = 0;
            }
        }

        System.out.println("  ✔  Cantidad: " + cantidad + " unidad(es)");
        return cantidad;
    }

    // ══════════════════════════════════════════════════════════
    //  RESUMEN DEL PEDIDO Y CONFIRMACIÓN
    // ══════════════════════════════════════════════════════════
    private boolean mostrarResumenYConfirmar(Pedido pedido) {
        System.out.println();
        System.out.println();
        System.out.println("  " + LINEA_DOBLE);
        System.out.println("  🛍   RESUMEN DE TU PEDIDO");
        System.out.println("  " + LINEA_DOBLE);
        System.out.println();
        System.out.printf("  %-22s %s%n",    "Estudiante:",    pedido.getNombreEstudiante());
        System.out.printf("  %-22s %s%n",    "Producto:",      pedido.getProducto().getNombre());
        System.out.printf("  %-22s \"%s\"%n","Mensaje:",       pedido.getMensajePersonalizado());
        System.out.printf("  %-22s %s%n",    "Tela reciclada:",pedido.getTipoTela());
        System.out.printf("  %-22s %d unidad(es)%n","Cantidad:", pedido.getCantidad());
        System.out.println();
        System.out.println("  " + LINEA_PUNTEO);
        System.out.printf("  %-22s $%,.0f c/u%n",
                "Precio unitario:", pedido.getProducto().getPrecio());
        System.out.printf("  %-22s $%,.0f%n",
                "TOTAL A PAGAR:",   pedido.getTotal());
        System.out.println("  " + LINEA_DOBLE);
        System.out.println();
        System.out.println("  🌱  Con tu pedido rescatamos ~1.2 kg de retazo de tela.");
        System.out.println();

        // Pedir confirmación
        String respuesta = "";
        while (!respuesta.equals("s") && !respuesta.equals("n")) {
            System.out.print("  ¿Confirmas el pedido? (S = Sí / N = No): ");
            respuesta = scanner.nextLine().trim().toLowerCase();
            if (!respuesta.equals("s") && !respuesta.equals("n")) {
                mostrarError("Responde S para confirmar o N para cancelar.");
            }
        }

        return respuesta.equals("s");
    }

    // ══════════════════════════════════════════════════════════
    //  CONFIRMACIÓN EXITOSA
    // ══════════════════════════════════════════════════════════
    private void mostrarConfirmacion(Pedido pedido) {
        System.out.println();
        System.out.println("  " + LINEA_DOBLE);
        System.out.println("  🎉  ¡PEDIDO CONFIRMADO EXITOSAMENTE!");
        System.out.println("  " + LINEA_DOBLE);
        System.out.printf ("  Número de pedido:  ECO-%d%n", pedido.getNumeroPedido());
        System.out.printf ("  Tiempo estimado:   5 a 7 días hábiles%n");
        System.out.printf ("  Punto de recogida: Bienestar Universitario%n");
        System.out.println("  " + LINEA_DOBLE);
        System.out.println();
    }

    // ══════════════════════════════════════════════════════════
    //  PEDIDO CANCELADO
    // ══════════════════════════════════════════════════════════
    private void mostrarCancelacion() {
        System.out.println();
        System.out.println("  " + LINEA_SIMPLE);
        System.out.println("  ✖  Pedido cancelado. No se realizó ningún cargo.");
        System.out.println("  " + LINEA_SIMPLE);
        System.out.println();
    }

    // ══════════════════════════════════════════════════════════
    //  ¿OTRO PEDIDO?
    // ══════════════════════════════════════════════════════════
    private boolean preguntarOtroPedido() {
        String respuesta = "";
        while (!respuesta.equals("s") && !respuesta.equals("n")) {
            System.out.print("  ¿Deseas realizar otro pedido? (S = Sí / N = No): ");
            respuesta = scanner.nextLine().trim().toLowerCase();
            if (!respuesta.equals("s") && !respuesta.equals("n")) {
                mostrarError("Responde S o N.");
            }
        }
        return respuesta.equals("s");
    }

    // ══════════════════════════════════════════════════════════
    //  HISTORIAL DE LA SESIÓN
    // ══════════════════════════════════════════════════════════
    private void mostrarHistorial() {
        System.out.println();
        System.out.println("  " + LINEA_DOBLE);
        System.out.println("  📋  HISTORIAL DE PEDIDOS — SESIÓN ACTUAL");
        System.out.println("  " + LINEA_DOBLE);
        System.out.printf("  %-10s %-20s %-20s %10s%n",
                "# Pedido", "Estudiante", "Producto", "Total");
        System.out.println("  " + LINEA_SIMPLE);

        double totalSesion = 0;

        for (Pedido p : historialPedidos) {
            System.out.printf("  ECO-%-6d %-20s %-20s $%,.0f%n",
                    p.getNumeroPedido(),
                    truncar(p.getNombreEstudiante(), 20),
                    truncar(p.getProducto().getNombre(), 20),
                    p.getTotal());
            totalSesion += p.getTotal();
        }

        System.out.println("  " + LINEA_SIMPLE);
        System.out.printf("  %-52s $%,.0f%n", "TOTAL DE LA SESIÓN:", totalSesion);
        System.out.println("  " + LINEA_DOBLE);
        System.out.println();
    }

    // ══════════════════════════════════════════════════════════
    //  DESPEDIDA
    // ══════════════════════════════════════════════════════════
    private void mostrarDespedida() {
        System.out.println();
        System.out.println("  " + LINEA_DOBLE);
        System.out.println("  🌿  Gracias por elegir EcoMerch.");
        System.out.println("      Tu merch. Tu historia. Cero desperdicios.");
        System.out.println("  " + LINEA_DOBLE);
        System.out.println();
    }

    // ══════════════════════════════════════════════════════════
    //  MÉTODOS AUXILIARES
    // ══════════════════════════════════════════════════════════

    /** Verifica si un String es un número entero positivo */
    private boolean esNumeroEntero(String texto) {
        if (texto == null || texto.isEmpty()) return false;
        try {
            Integer.parseInt(texto);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /** Muestra un mensaje de error formateado */
    private void mostrarError(String mensaje) {
        System.out.println();
        System.out.println("  ⚠  ERROR: " + mensaje);
        System.out.println();
    }

    /** Pausa y espera que el usuario presione ENTER */
    private void pausar(String mensaje) {
        System.out.print(mensaje);
        scanner.nextLine();
    }

    /** Limpia la consola (funciona en terminal real) */
    private void limpiarConsola() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    /** Trunca un String si excede el límite de caracteres */
    private String truncar(String texto, int limite) {
        if (texto.length() <= limite) return texto;
        return texto.substring(0, limite - 3) + "...";
    }
}
