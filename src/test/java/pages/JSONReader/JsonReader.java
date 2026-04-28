package pages.JSONReader;

import java.util.HashMap;
import java.util.Map;

public class JsonReader

{
//    public Map<String, Object> readJson(jsonFile)
//    {
//        Map<String, Object> data = new HashMap<>();
//        try {
//
//            data = objectMapper.readValue(new File(filePath), Map.class);
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//        return data;
//    }
//
//    public static void main(String[] args) throws IOException
//    {
//        File jsonFile = new File("C:\\Users\\teja\\Downloads\\Koovers-Webapp-QA-Automation-tejas\\Koovers-Webapp-QA-Automation-tejas\\src\\test\\resources\\JsonData\\DeliveryChallan.json");
//
//
//
//     //   File jsonFile = new File(System.getProperty("user.dir") + "/src/test/resources/JsonData/DeliveryChallan.json");
//
//        System.out.println(System.getProperty("user.dir"));
//
//        ObjectMapper objectMapper = new ObjectMapper();
//
//        JsonNode rootNode = objectMapper.readTree(jsonFile);
//
//
//        JsonNode posInvoiceItems = rootNode.get("posInvoiceItems");
//
//        if(posInvoiceItems.isArray())
//        {
//
//        }
//
//
//        System.out.println("name :  " + posInvoiceItems.toPrettyString());
//
//
//    }

    public Map<String, Object> readJson(String filePath) {
        Map<String, Object> data = new HashMap<>();
        try {

            // data = objectMapper.readValue(new File(filePath), Map.class);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return data;
    }

}
