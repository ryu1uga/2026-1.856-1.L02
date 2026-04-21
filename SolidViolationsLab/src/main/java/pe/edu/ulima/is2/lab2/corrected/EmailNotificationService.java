package pe.edu.ulima.is2.lab2.corrected;

public class EmailNotificationService implements INotificationService {

    @Override
    public void sendNotification(String type, String recipient, String message) {
        if (type.equals("EMAIL")) {
            System.out.println("Enviando email a " + recipient);
            System.out.println("Mensaje: " + message);
        } else {
            System.out.println("El tipo de mensaje no es válido");
        }
    }
}
