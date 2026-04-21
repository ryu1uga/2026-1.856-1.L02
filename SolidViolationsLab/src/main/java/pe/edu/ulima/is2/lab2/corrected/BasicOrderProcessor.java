package pe.edu.ulima.is2.lab2.corrected;

public class BasicOrderProcessor implements IOrderManager {
    @Override
    public void createOrder(String customerId, String[] productIds) {
        System.out.println("BOP - Creando pedido básico para cliente: " + customerId);
    }

    @Override
    public void cancelOrder(String orderId) {
        System.out.println("BOP - Cancelando pedido: " + orderId);
    }

    @Override
    public void updateOrderStatus(String orderId, String status) {
        System.out.println("BOP - Actualizando estado del pedido " + orderId + " a: " + status);
    }
}
