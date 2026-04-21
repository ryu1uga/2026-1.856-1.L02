package pe.edu.ulima.is2.lab2.corrected;

public class MockNotificationService implements INotificationService {
    @Override
    public void sendNotification(String type, String recipient, String message) {
        if (type.equals("EMAIL")) {
            System.out.println("Mostrando email de prueba a " + recipient);
            System.out.println("Mensaje: " + message);
        } else if (type.equals("SMS")) {
            System.out.println("Mostrando SMS de prueba a " + recipient + ": " + message);
        } else {
            System.out.println("El tipo de mensaje no es válido");
        } //hardcodeado los casos con if, pero en su implementación funcional, se dividiría por clases para no violar el Open Closed Principle.
    }
}
