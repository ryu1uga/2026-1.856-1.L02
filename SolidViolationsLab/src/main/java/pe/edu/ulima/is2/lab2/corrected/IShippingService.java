package pe.edu.ulima.is2.lab2.corrected;

public interface IShippingService {
    public void calculateShippingCost(String orderId);
    public void scheduleDelivery(String orderId, String date);
    public void trackShipment(String orderId);
}
