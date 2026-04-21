package pe.edu.ulima.is2.lab2.corrected;

public class OrderService {
    private INotificationService notificationService;
    private ILogger logger;
    private IOrderRepository repository;

    public OrderService(INotificationService notificationService, ILogger logger, IOrderRepository repository) {
        this.notificationService = notificationService;
        this.logger = logger;
        this.repository = repository;
    }

    public void processOrder(String customerId, String[] productIds, String notificationType) {
        logger.log("Iniciando procesamiento de pedido para cliente: " + customerId);

        // Lógica de negocio
        String customerData = repository.getCustomerData(customerId);
        logger.log("Datos de cliente obtenidos: " + customerData);

        // Crear pedido
        String orderId = "ORDER-" + System.currentTimeMillis();
        String orderData = "Pedido " + orderId + " para cliente " + customerId;

        // Guardar en base de datos
        repository.saveOrder(orderData);
        logger.log("Pedido guardado: " + orderId);

        // Enviar notificación (fuertemente acoplado)
        if ("EMAIL".equals(notificationType)) {
            notificationService.sendNotification("EMAIL", "customer@email.com",
                    "Su pedido " + orderId + " ha sido procesado");
        } else if ("SMS".equals(notificationType)) {
            notificationService.sendNotification("SMS", "+123456789",
                    "Pedido " + orderId + " confirmado");
        }
        // TODO: ¿Qué pasa si queremos agregar notificaciones push?

        logger.log("Pedido procesado completamente: " + orderId);
    }

    public void cancelOrder(String orderId) {
        logger.log("Cancelando pedido: " + orderId);

        // PROBLEMA: Si queremos cambiar a un logger diferente o
        // a un repositorio diferente, tenemos que modificar esta clase
        repository.saveOrder("CANCELLED: " + orderId);
        notificationService.sendNotification("EMAIL", "customer@email.com",
                "Su pedido " + orderId + " ha sido cancelado");

        logger.log("Pedido cancelado: " + orderId);
    }
}
