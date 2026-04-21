package pe.edu.ulima.is2.lab2.tests;

import pe.edu.ulima.is2.lab2.corrected.*;

public class SolidViolationsDemo {
    public static void main(String[] args) {
        System.out.println("=== DEMOSTRACIÓN DE VIOLACIONES SOLID ===\n");

        // TODO: Ejecutar ejemplos de cada violación
        // TODO: Mostrar problemas que causan
        // TODO: Ejecutar versiones corregidas
        // TODO: Comparar diferencias

        demonstrateSRPViolation();
        demonstrateOCPViolation();
        demonstrateLSPViolation();
        demonstrateISPViolation();
        demonstrateDIPViolation();
    }

    private static void demonstrateSRPViolation() {
        // TODO: Implementar demostración
        System.out.println("--- SRP Violation ---");
        User user = new User("Pepito",
                "pepito@ulima.edu.pe",
                "PREMIUM",
                250
        );

        DiscountCalculator calculator = new DiscountCalculator();
        UserReportGenerator generator = new UserReportGenerator(calculator);

        System.out.println(generator.generateUserReport(user));;
    }

    private static void demonstrateOCPViolation() {
        System.out.println("--- OCP Violation ---");
        // TODO: Implementar demostración
        PaymentProcessor procesador = new PaymentProcessor();
        IPaymentMethod tarjeta = new CreditCardPayment();
        IPaymentMethod bitcoin = new BitcoinPayment();
        IPaymentMethod transferencia = new BankTransferPayment();
        IPaymentMethod paypal = new PayPalPayment();

        procesador.registerPaymentMethod(tarjeta);
        procesador.registerPaymentMethod(bitcoin);
        procesador.registerPaymentMethod(transferencia);
        procesador.registerPaymentMethod(paypal);

        if (procesador.processPayment(tarjeta.getPaymentType(),
                400,
                "1234567890123456"
        )) {
            System.out.println("Proceso de pago correcto\n");
        } else {
            System.out.println("Error en el pago\n");
        }
    }

    private static void demonstrateLSPViolation() {
        System.out.println("--- LSP Violation ---");
        // TODO: Implementar demostración
        PhysicalProduct productoFisico = new PhysicalProduct(5, "producto fisico", 10);
        DigitalProduct productoDigital = new DigitalProduct("ulima.edu.pe", 64, "producto digital", 20);
        ServiceProduct servicio = new ServiceProduct(10, "servicio", 30);

        System.out.println("=== INFORMACION DEL PRODUCTO FISICO ===" +
                "\nPrecio final: " + productoFisico.calculatePrice() +
                "\nCosto de envío: " + productoFisico.calculateShippingCost() +
                "\nRequiere envío físico?: " + productoFisico.requiresPhysicalDelivery()
        );

        System.out.println("\n=== INFORMACION DEL PRODUCTO DIGITAL ===" +
                "\nPrecio final: " + productoDigital.calculatePrice() +
                "\nURL de descarga: " + productoDigital.getDownloadUrl() +
                "\nTamaño del archivo: " + productoDigital.getFileSize()
        );

        System.out.println("\n=== INFORMACION DEL PRODUCTO FISICO ===" +
                "\nPrecio final: " + servicio.calculatePrice());
        servicio.scheduleService();
        System.out.println(
                "Duración del servicio: " + servicio.getServiceDuration() + "\n"
        );
    }

    private static void demonstrateISPViolation() {
        System.out.println("--- ISP Violation ---");
        BasicOrderProcessor basicOrderProcessor = new BasicOrderProcessor();
        ShippingOrderProcessor shippingOrderProcessor = new ShippingOrderProcessor();
        CompleteOrderProcessor completeOrderProcessor = new CompleteOrderProcessor(basicOrderProcessor);
        String[] listaProductos = {"producto1", "producto2"};

        System.out.println("=== SEGUIMIENTO DE PEDIDO UTILIZANDO BASIC ORDER PROCESSOR ===");
        completeOrderProcessor.pruebaBasicOrderProcessor("cliente1", listaProductos, "pedido1", "estado1");

        completeOrderProcessor = new CompleteOrderProcessor(shippingOrderProcessor);

        System.out.println("\n=== SEGUIMIENTO DE PEDIDO UTILIZANDO SHIPPING ORDER PROCESSOR ===");
        completeOrderProcessor.pruebaShippingOrderProcessor("cliente2", listaProductos, "pedido2", "estado2", "10 soles", "22 de abril de 2026");
    }

    private static void demonstrateDIPViolation() {
        System.out.println("\n--- DIP Violation ---");
        OrderService orderService = new OrderService(new MockNotificationService(), new MockLogger(), new MockRepository());
        String[] productos = {"producto1", "producto2"};
        orderService.processOrder("cliente1", productos, "SMS");
        orderService.cancelOrder("pedido1");
    }
}