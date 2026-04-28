package pages.JSONReader;

public class MainClass {

    public static void main(String[] args) {
        // String filepath=
        // "C:\\Users\\teja\\Downloads\\Koovers-Webapp-QA-Automation-tejas\\Koovers-Webapp-QA-Automation-tejas\\src\\test\\resources\\devconfiguration.properties";
        // String filepath
        // ="C:\\Users\\teja\\Downloads\\Koovers-Webapp-QA-Automation-tejas\\Koovers-Webapp-QA-Automation-tejas\\src\\test\\resources\\JsonData\\Test.xml";
        String filepath = "C:\\Users\\teja\\Downloads\\Koovers-Webapp-QA-Automation-tejas\\Koovers-Webapp-QA-Automation-tejas\\src\\test\\resources\\JsonData\\TestData.json";

        System.out.println("Data is : " + new FileDataReader().getData(filepath).get("Data"));
    }
}
