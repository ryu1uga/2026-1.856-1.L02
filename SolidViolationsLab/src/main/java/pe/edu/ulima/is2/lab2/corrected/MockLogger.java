package pe.edu.ulima.is2.lab2.corrected;

import java.text.SimpleDateFormat;
import java.util.Date;

public class MockLogger implements ILogger {
    @Override
    public void log(String message) {
        String timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
        System.out.println("Mostrando el log de prueba: " + timestamp + " - " + message + "\n");
    }
}
