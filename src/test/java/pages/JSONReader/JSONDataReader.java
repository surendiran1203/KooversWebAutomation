package pages.JSONReader;// package pages.JSONReader;

//
//import java.io.FileNotFoundException;
//import java.io.IOException;
//import java.nio.file.Files;
//import java.nio.file.Paths;
//
//public class JSONDataReader {
//
//    private String filePath;
//
//    // Constructor to set file path
//    public JSONDataReader(String filePath) {
//        this.filePath = filePath;
//    }
//
//    public JSONObject readData()
//
//    {
//        JSONObject jsonObject = null;
//        try {
//
//            String content = new String(Files.readAllBytes(Paths.get(filePath)));
//
//            jsonObject = new JSONObject(content);
//        } catch (FileNotFoundException e) {
//            System.out.println("Error: The file " + filePath + " was not found.");
//        } catch (IOException e) {
//            System.out.println("Error reading the file " + filePath + ".");
//        } catch (Exception e) {
//            System.out.println("Error: The file " + filePath + " is not a valid JSON.");
//        }
//        return jsonObject;
//
//    }
//
//}