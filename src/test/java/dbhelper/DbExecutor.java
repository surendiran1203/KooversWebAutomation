package dbhelper;

import java.util.List;
import java.util.Map;

public class DbExecutor {
    DbConfig dbConfig = new DbConfig();

    public String getQueries(String query, String value) {

        return String.format(query, value);
    }

    public List<Map<String, String>> getCustomerDetails(String name) {
        List<Map<String, String>> data1 = DbUtils.getCustomersDBData(getQueries(Queries.customer_query, name));
        System.out.println(data1);
        return data1;
    }

    public List<Map<String, String>> getOrderDetails(String Id) {
        List<Map<String, String>> result = DbUtils.getOrderDBData(getQueries(Queries.orderquery, Id));
        System.out.println(result);
        return result;
    }

    public void updateInvoiceDate(String invoiceDate, String invoiceNumber) {
  // This method is handling Sushas
//       int res=DbUtils.updateDate(String.format(Queries.updateInvoiceDatePostInvoiceItems,invoiceDate,invoiceNumber));
//        System.out.println("pos_invoice_item  Invoice date successfully updated   "+res);
//        int pos_res = DbUtils.updateDate(String.format(Queries.updateInvoiceDatePosInvoice,invoiceDate,invoiceNumber));
//        System.out.println("pos_invoice Invoice date successfully updated   "+pos_res);

    }

    public List<Map<String, String>> getVehicleOrderDetails(String Id) {
        List<Map<String, String>> result = DbUtils.getPosOrderDBData(getQueries(Queries.orderquery1, Id));
        System.out.println(result);
        return result;
    }

    public List<Map<String, String>> getVehiclePartNumberOrderDetails(String Id) {
        List<Map<String, String>> result = DbUtils.getPosOrderDBDataByPartCode(getQueries(Queries.orderquery2, Id));
        System.out.println(result);
        return result;
    }

    public Map<String, String> getsalesOrderDetails(String name) {
        Map<String, String> result = DbUtils.getSalesOrder(getQueries(Queries.salesOrderquery, name));
        System.out.println(result);
        return result;

    }

    public String fetchInvoiceNo() {
        String number = DbUtils.getInvoiceNo(Queries.invoiceNo);
        System.out.println("The number is " + number);
        return number;
    }

    public String fetchDeliveredInvoiceNo() {
        String number = DbUtils.getInvoiceNo(Queries.deliveredInvoiceNo);
        System.out.println("The delivered invoice status " + number);
        return number;
    }

    public String fetchOrderId(String orderIdValue) {
        System.out.println(getQueries(Queries.orderId, orderIdValue));
        String number = DbUtils.getOrderId(getQueries(Queries.orderId, orderIdValue));
        System.out.println("The delivered invoice status " + number);
        return number;
    }

    public String matInventoryId(String invoiceNo) {
        System.out.println(getQueries(Queries.mat_inventoryID, invoiceNo));
        String number = DbUtils.getOrderId(getQueries(Queries.mat_inventoryID, invoiceNo));
        System.out.println("The delivered invoice status " + number);
        return number;
    }

    public String fetchInsuranceNumber() {
        String number = DbUtils.getInsuranceNo(Queries.insuranceOrderNumber);
        System.out.println("The Insurance invoice status " + number);
        return number;
    }

    public String fetchReturnOrderInvoiceNumber() {
        String number = DbUtils.getReturnOrderInvoice(Queries.returnOrderInvoice);
        System.out.println("The Return Order invoice status " + number);
        return number;
    }

    public String fetchCreditNoteNumber() {
        String number = DbUtils.getCreditNoteNumber(Queries.creditNoteNumber);
        System.out.println("The Credit NOte number is" + number);
        return number;
    }

    public String fetchIrnStatusFailureInvoiceNumber() {
        String number = DbUtils.getIrnFailureInvoiceNo(Queries.irnStatusFailure);
        System.out.println("The orn failure invoice number is" + number);
        return number;
    }

    public String fetchOpenStatusInvoiceNumber() {
        String number = DbUtils.getOpenStatusInvoiceNo(Queries.openStatusFailure);
        System.out.println("The orn Open Status invoice number is" + number);
        return number;
    }

    public String fetchNinetyMinInvoiceNumber() {
        String number = DbUtils.getNinetyMinInvoiceNo(Queries.ninetyMinInvoice);
        System.out.println("The orn Ninety Min invoice number is" + number);
        return number;
    }

    public String fetchInvoiceId(String orderId) {
        String number = DbUtils.getInvoiceId(getQueries(Queries.invoiceId, orderId));
        System.out.println("The orn invoiceId is" + number + "the orderId is "+orderId);
        return number;
    }

    public String fetchInvoiceItemId(String orderId) {
        String number = DbUtils.getInvoiceItemId(getQueries(Queries.invoiceItemId, orderId));
        System.out.println("The orn invoiceId is" + number);
        return number;
    }

    public List<String> fetchIdAndStockRefId_material_stock_issue(String invoiceId) {
        List<String> number = DbUtils
                .getIdAndStockRefId_mat_Stock(getQueries(Queries.idAndStockRefID_matStockIssue, invoiceId));
        System.out.println("The StockRefId and ID  is" + number);
        return number;
    }

    public List<String> fetchIdAndStockRefId_material_inventory(String invoice) {
        List<String> number = DbUtils
                .getIdAndStockRefId_mat_Inventory(getQueries(Queries.idAndStockRefID_matInventory, invoice));
        System.out.println("The StockRefId and ID  is" + number);
        return number;
    }

    public Map<String, String> verifyStockWareHouseData(String invoiceNo) {
        Map<String, String> data = DbUtils.getStockDeductionData(getQueries(Queries.verifyStockDeduction, invoiceNo));
        System.out.println("The issue result is" + data);
        return data;
    }

    public String fetchNinetyMinCustomerName() {
        String number = DbUtils.getNinetyMinCustomerName(Queries.ninetyMinCustomerName);
        System.out.println("The  Ninety Min customer name is" + number);
        return number;
    }

    public String fetchDispatchInvoiceNumber() {
        String number = DbUtils.getDispatchInvoiceNUmber(Queries.dispatchInvoice);
        System.out.println("The Dispatch invoice number" + number);
        return number;
    }

    public Map<String, String> fetchProformaInvoiceNumber() {
        Map<String, String> number = DbUtils.getProformaInvoiceNUmber(Queries.proformaInvoice);
        System.out.println("The Proforma Details" + number);
        return number;
    }

    public Map<String, String> fetchProformaIgstInvoiceNumber() {
        Map<String, String> number = DbUtils.getProformaIGSTInvoiceNUmber(Queries.proformaIgstInvoice);
        System.out.println("The Proforma-IGST Details" + number);
        return number;
    }

    public String fetchDispatchCustomerName() {
        String name = DbUtils.getMaterialDispatchCustomerName(Queries.dispatchCustomerName);
        System.out.println("The Dispatch Customer Name" + name);
        return name;
    }

    public Map<String, String> fetchCreditNoteNumberAndDate() {
        Map<String, String> data = DbUtils.getCreditNoteNumberAndDate(Queries.creditNoteNUmberAndDate);
        System.out.println("The Credit Note Data is " + data);
        return data;
    }
}
