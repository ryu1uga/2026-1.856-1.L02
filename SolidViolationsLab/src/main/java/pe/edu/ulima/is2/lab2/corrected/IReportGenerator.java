package pe.edu.ulima.is2.lab2.corrected;

public interface IReportGenerator {
    public String generateOrderReport(String orderId);
    public String generateDailyReport(String date);
    public String generateCustomerReport(String customerId);
}
