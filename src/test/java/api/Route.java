package api;

public class Route {
    public static final String LOGIN = "/v2/user/login";
    public static final String VEHICLE_LIST = "/vehicle/getlist";
    public static final String LOCATION = "/geo/address/";
    public static final String REFRESH = "/btobCustomer/getAllByParentBranch/cb0001/";
    public static final String createOrder = "/salesOrder/addSalesOrder";
    public static final String getOrder = "/salesOrder/getById/";
    public static final String partsorder = "/posOrder/addConfirmedOrder";
    public static final String salesorder = "/salesOrder/addSalesOrder";
    public static final String invoice = "/posInvoice/saveInvoice";
    public static final String vendor = "/v1/vendor";
    public static final String vendorDetails="http://192.168.1.136:8080/kstage/rest/v1/vendor/";
    public static final String customer = "/btobCustomer/add";
    public static final String productCodeCheck = "/materialMST/getMaterialListByMatCode/cb0001/{code}//";
    public static final String availableQty = "/materialInventory/getStockByPartCodeAndRack/cb0001/225100/%s";
    public static final String createPartsOrder = "/posOrder/addPosOrder";
    public static final String addInventory = "/materialInventory/add";
    public static final String ninetyMinDelivery = "/posInvoice/saveInvoice";
    public static final String salesInvoice = "/posInvoice/v1/saveInvoice";
    public static final String returnOrder = "/materialInventory/addReturnItem";
    public static final String approveReturn = "/v1/materialInventory/returnStatus";
    public static final String getInvoice = "/posInvoice/getById/%s";
    public static final String addIgstInventory = "/materialInventory/add";
    public static final String createCustomer = "/btobCustomer/add";
    public static final String deliveryChallan = "/posInvoice/newSaveDeliveryChallan";
    public static final String stockEntryByPartCode = "/materialInventory/add";
    public static final String purchaseorder = "/purchaseOrder/add";
    public static final String addstock = "/v1/materialInventory";
    public static final String getPurhaseOrderDetails="http://192.168.1.136:8080/kstage/rest/materialInventory/getInvDetailsByPurchaseOrder/cb0001/";
    public static final String createinvoice = "/vendorInvoice/add";
    public static final String returnApproval = "/materialStockIssue/updateReturnStatus";
    public static final String saveInvoice = "/posInvoice/saveInvoice";
    public static final String getMaterialStock = "/materialInventory/getStockByPartCodeAndRack/cb0001/225100/";
    public static final String customerPriceListTOD = "/materialPriceMST/savePriceList";
    public static final String posInvoiceV1 = "/posInvoice/v1/saveInvoice";
    public static final String saveDebitNote = "/vendorInvoice/debitNoteSave";
    public static final String addCreditNote = "/posInvoice/addCreditNote";
    public static final String returnApprovalReq = "/materialStockIssue/addVendorReturn";
    public static final String poOrderStockEntry = "/v1/materialInventory/stockEntries";
    public static final String confirmOrder = "/posOrder/addConfirmedOrder";
    public static final String findByOrderId = "/posOrder/getById/%s";
    public static final String updatePartsOrder = "/posOrder/update";
    public static final String returnItem = "/v1/posInvoice/returnItems";
    public static final String convertHoldToInvoice = "/v1/posInvoice/convertHoldInvoice";

}
