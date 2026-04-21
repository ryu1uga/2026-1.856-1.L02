package pe.edu.ulima.is2.lab2.corrected;

public class ServiceProduct extends Product implements IServiceable {
    private int duration;

    public ServiceProduct(int duration, String name, double basePrice) {
        super(name, basePrice);
        this.duration = duration;
    }

    @Override
    public double calculatePrice() {
        return basePrice * 1.1;
    }

    @Override
    public void scheduleService() {
        System.out.println("Se registró un servicio con duración " + duration);
    }

    @Override
    public int getServiceDuration() {
        return duration;
    }
}
