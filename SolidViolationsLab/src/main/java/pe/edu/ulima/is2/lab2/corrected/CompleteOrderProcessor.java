package pe.edu.ulima.is2.lab2.corrected;

public class CompleteOrderProcessor {
    private IOrderManager orderManager;
    private IPaymentHandler paymentHandler;
    private IShippingService shippingService;
    private IInventoryManager inventoryManager;
    private INotificationSender notificationSender;
    private IReportGenerator reportGenerator;

    public <T extends IOrderManager> CompleteOrderProcessor(T processor) {
        this.orderManager = processor;

        // Verificamos dinámicamente si también es un servicio de envío
        if (processor instanceof IPaymentHandler) {
            this.paymentHandler = (IPaymentHandler) processor;
        }
        if (processor instanceof IShippingService) {
            this.shippingService = (IShippingService) processor;
        }
        if (processor instanceof IInventoryManager) {
            this.inventoryManager = (IInventoryManager) processor;
        }
        if (processor instanceof INotificationSender) {
            this.notificationSender = (INotificationSender) processor;
        }
        if (processor instanceof IReportGenerator) {
            this.reportGenerator = (IReportGenerator) processor;
        }
    }

    public void pruebaBasicOrderProcessor(String customerId, String[] productIds, String orderId, String state) {
        orderManager.createOrder(customerId, productIds);
        orderManager.cancelOrder(orderId);
        orderManager.updateOrderStatus(orderId, state);
    }

    public void pruebaShippingOrderProcessor(String customerId, String[] productIds, String orderId, String state, String shippingCost, String date) {
        orderManager.createOrder(customerId, productIds);
        orderManager.cancelOrder(orderId);
        orderManager.updateOrderStatus(orderId, state);
        shippingService.calculateShippingCost(shippingCost);
        shippingService.scheduleDelivery(orderId, date);
        shippingService.trackShipment(orderId);
    }
}
