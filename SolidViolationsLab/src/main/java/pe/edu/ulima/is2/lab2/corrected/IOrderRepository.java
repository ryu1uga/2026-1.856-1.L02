package pe.edu.ulima.is2.lab2.corrected;

public interface IOrderRepository {
    public void saveOrder(String orderData);
    public String getCustomerData(String customerId);
}
