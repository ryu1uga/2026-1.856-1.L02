package pe.edu.ulima.is2.lab2.corrected;

public class ShippingOrderProcessor implements IOrderManager, IShippingService {
    @Override
    public void createOrder(String customerId, String[] productIds) {
        System.out.println("SOP - Creando pedido básico para cliente: " + customerId);
    }

    @Override
    public void cancelOrder(String orderId) {
        System.out.println("SOP - Cancelando pedido: " + orderId);
    }

    @Override
    public void updateOrderStatus(String orderId, String status) {
        System.out.println("SOP - Actualizando estado del pedido " + orderId + " a: " + status);
    }

    @Override
    public void calculateShippingCost(String orderId) {
        System.out.println("SOP - Calculando el costo de envío del pedido: " + orderId);
    }

    @Override
    public void scheduleDelivery(String orderId, String date) {
        System.out.println("SOP - Registrando el envío del pedido " + orderId + " para: " + date);
    }

    @Override
    public void trackShipment(String orderId) {
        System.out.println("SOP - rastreando el estado de envío del pedido: " + orderId);
    }
}
