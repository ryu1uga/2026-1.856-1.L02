package pe.edu.ulima.is2.lab2.corrected;

public interface INotificationSender {
    public void sendOrderConfirmation(String orderId);
    public void sendShippingNotification(String orderId);
    public void sendDeliveryNotification(String orderId);
}
