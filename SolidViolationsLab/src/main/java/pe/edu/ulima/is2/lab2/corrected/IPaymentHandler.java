package pe.edu.ulima.is2.lab2.corrected;

public interface IPaymentHandler {
    public boolean processPayment(String orderId, String method, String data);
    public void processRefund(String orderId, double amount);
}
