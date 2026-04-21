package pe.edu.ulima.is2.lab2.corrected;

public class MockRepository implements IOrderRepository {
    @Override
    public void saveOrder(String orderData) {
        System.out.println("Mostrando datos por guardar en base de datos: " + orderData);
    }

    @Override
    public String getCustomerData(String customerId) {
        return "Datos del cliente " + customerId + " de prueba";
    }
}
