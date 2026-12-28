import java.util.Locale;

public class ValidadorPedido {

    public String confirmar(String producto, int cantidad, double precioUnitario, int stockDisponible)
            throws NegocioException {
        if (producto == null || producto.isBlank()) {
            throw new DatosPedidoInvalidosException("producto", "El nombre del producto no puede ser nulo o vacio.");
        }
        if (cantidad <= 0) {
            throw new DatosPedidoInvalidosException("cantidad", "La cantidad debe ser mayor que 0.");
        }
        if (precioUnitario <= 0) {
            throw new DatosPedidoInvalidosException("precioUnitario", "El precio unitario debe ser mayor que 0.");
        }
        if (cantidad > stockDisponible) {
            throw new StockInsuficienteException(producto, stockDisponible, cantidad);
        }

        double total = cantidad * precioUnitario;
        return String.format(
            Locale.US,
            "Pedido confirmado: %s | cantidad=%d | unitario=%.2f | total=%.2f",
            producto.trim(),
            cantidad,
            precioUnitario,
            total
        );
    }
}
