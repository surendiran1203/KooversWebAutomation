package pages.JSONReader;// package pages.JSONReader;

//
//public class JSONRead {
//
//    public static void main(String[] args) {
//        // Initialize the JSONDataReader.java with the path to the JSON file
//        JSONDataReader jsonReader = new JSONDataReader(
//                "C:\\Users\\teja\\Downloads\\Koovers-Webapp-QA-Automation-tejas\\Koovers-Webapp-QA-Automation-tejas\\src\\test\\resources\\JsonData\\TestData.json");
//
//        // Fetch the entire JSON data
//        JSONObject data = jsonReader.readData();
//
//        // Check if the data is not null and then use it
//        if (data != null) {
//            // Direct access to the fields in the root JSON object
//            String dataField = data.getString("data");
//            String baseUrl = data.getString("Baseurl");
//            String customerUrl = data.getString("Customer_url");
//            String dbHost = data.getString("DB_HOST");
//            String dbName = data.getString("DB_NAME");
//            String dbPassword = data.getString("DB_PASSWORD");
//            String dbPort = data.getString("DB_PORT");
//            String dbUser = data.getString("DB_USER");
//            String deliveryChallanNumber = data.getString("DeliveryChallanNumber");
//            String deliveryChallanPrintUrl = data.getString("DeliveryChallanRegularPrintURl");
//            String deliveryPickListPrintUrl = data.getString("DeliveryPickListPrintUrl");
//            String excelData = data.getString("EXCEL_DATA");
//            String homeUrl = data.getString("Home_url");
//            String sheetName = data.getString("SHEET_NAME");
//            String userName = data.getString("UserName");
//            String approvedBy = data.getString("approvedby");
//            String code = data.getString("code");
//            String customerName = data.getString("customername");
//            String materialDetails = data.getString("materialdetails");
//            String partCode = data.getString("partcode");
//            String password = data.getString("password");
//            String vehicleNumber = data.getString("vehiclenumber");
//            String vendorName = data.getString("vendorName");
//
//            // Accessing nested JSON objects (e.g., "damagedStock", "deliverychallan", etc.)
//            JSONObject damagedStock = data.getJSONObject("damagedStock");
//            String damagedStockMessage = damagedStock.getString("updatemessage");
//
//            JSONObject damagedStockPage = data.getJSONObject("damagedStockPage");
//            String partCodeDamagedStockPage = damagedStockPage.getString("partcode");
//
//            JSONObject deliveryChallan = data.getJSONObject("deliverychallan");
//            String cancelInvoiceMessage = deliveryChallan.getString("cancelinvoicemessage");
//            String invoiceCreateSuccessMessage = deliveryChallan.getString("invoicecreatesuccessdmessage");
//            String invoiceUpdateSuccessMessage = deliveryChallan.getString("invoiceupdatedmessage");
//            String itemStatusUpdateMessage = deliveryChallan.getString("itemstatusupdatedmessage");
//            String rackNumberDeliveryChallan = deliveryChallan.getString("racknumber");
//
//            JSONObject intraBranchStockEntryPage = data.getJSONObject("intraBranchstockentrypage");
//            String rackNumberIntraBranch = intraBranchStockEntryPage.getString("racknumber");
//
//            JSONObject intraBranchStockEntry = data.getJSONObject("intrabranchstockentry");
//            String updateSuccessMessageIntraBranch = intraBranchStockEntry.getString("updatesuccessmessage");
//
//            JSONObject intraBranchStockEntryDC = data.getJSONObject("intrabranchstockentrydc");
//            String updateSuccessMessageIntraBranchDC = intraBranchStockEntryDC.getString("updatesuccessmessage");
//
//            JSONObject poListManager = data.getJSONObject("polistmanager");
//            String atLeastOneItem = poListManager.getString("atleastoneitem");
//            String billingAddress = poListManager.getString("billingaddress");
//            String billingErrorMessage = poListManager.getString("billingerrormessage");
//            String createOrderSuccessMessage = poListManager.getString("createordesuccess");
//            String partName = poListManager.getString("partName");
//            String partNumber = poListManager.getString("partnumber");
//            String shippingAddress = poListManager.getString("shippingaddress");
//            String stockEntrySuccessMessage = poListManager.getString("stockentrysuccessfull");
//
//            JSONObject rackStockTransferPage = data.getJSONObject("rackStockTransferPage");
//            String transferSuccessMessage = rackStockTransferPage.getString("transfersuccessmessage");
//
//            JSONObject rackStockTransferPageDetails = data.getJSONObject("rackstocktransferpage");
//            String rackNumberRackStock = rackStockTransferPageDetails.getString("racknumber");
//
//            JSONObject stockEntryByPartCode = data.getJSONObject("stockentrybypartcode");
//            String partNumberStockEntry = stockEntryByPartCode.getString("partnumber");
//            String purchaseOrderItemsUploadSuccessMessage = stockEntryByPartCode
//                    .getString("purchaseorderitemsuploadsuccessfullmessage");
//            String rackNumberStockEntry = stockEntryByPartCode.getString("racknumber");
//            String updateSuccessMessageStockEntry = stockEntryByPartCode.getString("updatesuccessmessage");
//
//            String stockEntryByPartCodePageVehicleDetails = data.getString("stockentrybypartcodepagevehicledetails");
//            String url = data.getString("url");
//
//            // Example of how to use the data
//            System.out.println("Data: " + dataField);
//            System.out.println("Base URL: " + baseUrl);
//            System.out.println("Customer URL: " + customerUrl);
//            System.out.println("DB Host: " + dbHost);
//            System.out.println("Material Details: " + materialDetails);
//            System.out.println("Vehicle Number: " + vehicleNumber);
//            System.out.println("Vendor Name: " + vendorName);
//
//            // Accessing nested fields
//            System.out.println("Damaged Stock Update Message: " + damagedStockMessage);
//            System.out.println("Part Code from Damaged Stock Page: " + partCodeDamagedStockPage);
//            System.out.println("Invoice Create Success Message: " + invoiceCreateSuccessMessage);
//            System.out.println("Rack Number (Delivery Challan): " + rackNumberDeliveryChallan);
//        }
//    }
//}
