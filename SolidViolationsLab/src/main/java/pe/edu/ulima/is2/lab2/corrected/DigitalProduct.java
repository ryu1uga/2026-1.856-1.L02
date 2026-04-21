package pe.edu.ulima.is2.lab2.corrected;

public class DigitalProduct extends Product implements IDownloadable {
    private String downloadUrl;
    private long fileSize;

    public DigitalProduct(String downloadUrl, long fileSize, String name, double basePrice) {
        super(name, basePrice);
        this.downloadUrl = downloadUrl;
        this.fileSize = fileSize;
    }

    @Override
    public double calculatePrice() {
        return basePrice;
    }

    @Override
    public String getDownloadUrl() {
        return downloadUrl;
    }

    @Override
    public long getFileSize() {
        return fileSize;
    }
}
