package pages.JSONReader;

public interface FileReader {

    public void readFile(String filePath);

    public String getCustomerName();
//    Map<String, Object> readJson(String filePath);
//    Map<String, Object> readXml(String filePath);
//    Map<String, String> readProperties(String filePath);
}
