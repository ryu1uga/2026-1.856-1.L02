package pe.edu.ulima.is2.lab2.corrected;

public interface IOrderManager {
    public void createOrder(String customerId, String[] productIds);
    public void cancelOrder(String orderId);
    public void updateOrderStatus(String orderId, String status);
}
