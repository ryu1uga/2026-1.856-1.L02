package pe.edu.ulima.is2.lab2.corrected;

public interface IInventoryManager {
    public boolean checkProductAvailability(String productId, int quantity);
    public void reserveProduct(String productId, int quantity);
    public void releaseProductReservation(String productId, int quantity);
}
