package pages.JSONReader;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

public class FileDataReader {

    private final ObjectMapper objectMapper = new ObjectMapper();

    public Map<String, Object> readJson(String filePath) {
        Map<String, Object> data = new HashMap<>();
        try {

            data = objectMapper.readValue(new File(filePath), Map.class);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return data;
    }

    public Map<String, Object> readXml(String filePath) {
        Map<String, Object> data = new HashMap<>();
        try {

            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(new File(filePath));
            document.getDocumentElement().normalize();
            Element root = document.getDocumentElement();
            NodeList nodeList = root.getChildNodes();

            for (int i = 0; i < nodeList.getLength(); i++) {
                Node node = nodeList.item(i);

                if (node.getNodeType() == Node.ELEMENT_NODE) {
                    Element element = (Element) node;

                    data.put(element.getTagName(), element.getTextContent().trim());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return data;
    }

    public Map<String, String> readProperties(String filePath) {
        Map<String, String> data = new HashMap<>();
        try (InputStream input = new FileInputStream(filePath)) {
            Properties properties = new Properties();
            properties.load(input);

            for (String key : properties.stringPropertyNames()) {
                data.put(key, properties.getProperty(key));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return data;
    }

    public Map<?, ?> readFile(String filePath) {
        if (filePath.endsWith(".json")) {
            return readJson(filePath);
        } else if (filePath.endsWith(".xml")) {
            return readXml(filePath);
        } else if (filePath.endsWith(".properties")) {
            return readProperties(filePath);
        } else {
            System.out.println("Unsupported file format.");
            return new HashMap<>();
        }
    }

    public Map<?, ?> getData(String filePath) {

        FileDataReader fileDataReader = new FileDataReader();

        Map<?, ?> data = fileDataReader.readFile(filePath);

        return data;

    }
}
