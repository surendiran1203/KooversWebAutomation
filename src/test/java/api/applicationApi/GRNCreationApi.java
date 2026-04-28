package api.applicationApi;

import api.DataProvider;

import api.POJO.GRNCreation.*;

import api.POJO.ReturnOrder;

import api.POJO.VendorReturnApproval.VendorReturnApproval;

import api.RestResource;

import api.Route;

import com.github.javafaker.Faker;

import context.ScenarioContext;

import io.restassured.response.Response;

import java.time.LocalDate;

import java.util.HashMap;

import java.util.List;

import java.util.Map;

import java.util.Objects;

import static api.RestResource.getCookieAndToken;

public class GRNCreationApi {

    DataProvider dataProvider = new DataProvider();
    public GRNPurchaseOrderCreation createPurchaseorder;
    public GRNCreation[] addStock;
    public GRNVendorInvoice createVendorinvoice;
    public VendorReturnReq[] vendorReturnReq;
    public ScenarioContext scenarioContext;
    public VendorInvoiceReturnApproval[] vendorInvoiceReturnApproval;
    public String vendorInvoiceNum = String.valueOf(new Faker().number().randomNumber(9, true));
    public static final String vendorinvoiceid = String.valueOf(new Faker().number().randomNumber(8, true));
    public static final String invocieMid = String.valueOf(new Faker().number().randomNumber(8, true));
    public static String Matcode = null;
    public static String mrp = null;
    public static String pd = null;

    public Map<String, String> AddstockToPO(String purchaseorderid1,String poitemid) {
        HashMap<String, String> result = new HashMap<>();
        addStock = (GRNCreation[]) dataProvider.getData(String.valueOf(Ordersquery.GRNNUMBER_CREATION));
        for (GRNCreation addStock1 : addStock) {
            addStock1.setPurchaseOrderId(purchaseorderid1);
            addStock1.setPurchaseOrderItemId(poitemid);
            addStock1.setVdrInvoiceDt(new RestResource().dbDateFormatter(LocalDate.now().toString()));
            addStock1.setBatchGoodsReceivedDate(new RestResource().dbDateFormatter(LocalDate.now().toString()));
            addStock1.setVendorInvoiceNum(vendorInvoiceNum);
        }
        RestResource.post(Route.addstock, addStock);
        Response response = RestResource.get(Route.getPurhaseOrderDetails + purchaseorderid1);
        result.put("vinvoicenum", response.path("RESPONSE_BODY[0].vendorInvoiceNum"));
        result.put("vendorname", response.path("RESPONSE_BODY[0].vendorName"));
        result.put("warehousename", response.path("RESPONSE_BODY[0].warehouseName"));
        result.put("grnnumber", response.path("RESPONSE_BODY[0].batchId"));
        return result;
    }

    public Map<String, String> createPurchaseOrder() {
        HashMap<String, String> result = new HashMap<>();
        createPurchaseorder = (GRNPurchaseOrderCreation) dataProvider.getData(String.valueOf(Ordersquery.GRNPURCHASE_ORDER));
        createPurchaseorder.setPoApprovedDate(new RestResource().dbDateFormatter(LocalDate.now().toString()));
        createPurchaseorder.setPoDt(new RestResource().dbDateFormatter(LocalDate.now().toString()));
        List<PurchaseOrderItemsList> items = createPurchaseorder.getPurchaseOrderItemsList();
        if (!items.isEmpty()) {
            PurchaseOrderItemsList item = items.get(0);
        }
        Response response = RestResource.post(Route.purchaseorder, createPurchaseorder);
        result.put("ponum", response.path("RESPONSE_BODY.poNum"));
        result.put("vendorname", response.path("RESPONSE_BODY.vendorName"));
        result.put("purchaseorderid", response.path("RESPONSE_BODY.id"));
        result.put("purchaseOrderItemID", response.path("RESPONSE_BODY.purchaseOrderItemsList[0].id"));
        return result;

    }

    public Map<String, String> CreateVendorInvoice(String vinvoicenum, String grnNumber) {
        HashMap<String, String> result = new HashMap<>();
        createVendorinvoice = (GRNVendorInvoice) dataProvider.getData(String.valueOf(Ordersquery.CREATE_VENDOR_INVOICE_FOR_GRN));
        createVendorinvoice.setInvoiceDt(new RestResource().dbDateFormatter(LocalDate.now().toString()));
        createVendorinvoice.setInvoiceNum(vinvoicenum);
        createVendorinvoice.setGrnNumber(grnNumber);
        List<VendorInvoiceItemsList> items = createVendorinvoice.getVendorInvoiceItemsList();
        if (!items.isEmpty()) {
            VendorInvoiceItemsList item = items.get(0);
            item.setInvoiceNum(vinvoicenum);
            item.setGrnNumber(grnNumber);
            Matcode = item.getMatCode();
            mrp = String.valueOf(item.getMaxRetailPrice());
            pd = String.valueOf(item.getDiscount());
        }
        Response response = RestResource.post(Route.createinvoice, createVendorinvoice);
        result.put("invoicetype", response.path("RESPONSE_BODY.invoiceType"));
        result.put("invoiceDt", response.path("RESPONSE_BODY.invoiceDt"));
        result.put("invoicenum", response.path("RESPONSE_BODY.invoiceNum"));
        result.put("grnnumber", response.path("RESPONSE_BODY.grnNumber"));
        return result;

    }

    public Map<String, String> vendorReturnRequest(String vInvoiceNum) {
        HashMap<String, String> result = new HashMap<>();
        vendorReturnReq = (VendorReturnReq[]) dataProvider.getData(String.valueOf(Ordersquery.VENDOR_INVOICE_RETURN_REQUEST));
        for (VendorReturnReq returnApproveVendor : vendorReturnReq) {
            returnApproveVendor.setInvoiceNum(vInvoiceNum);
            returnApproveVendor.setInvoiceId(vendorinvoiceid);
            returnApproveVendor.setItemReturnDt(new RestResource().dbDateFormatter(LocalDate.now().toString()) + " " + new RestResource().currentLocalTime());

        }

        Response response = RestResource.post(Route.returnApprovalReq, vendorReturnReq);
        List<String> list = response.path("RESPONSE_BODY.invoiceNum");
        for (int i = 0; i < list.size(); i++) {
            if (Objects.equals(list.get(i), vInvoiceNum)) {
                String path = String.format("RESPONSE_BODY[%d].invoiceNum", i);
                result.put("vendorInvoiceNum", response.path(path));
            }
        }

        return result;
    }

    public Map<String, String> vendorReturnApproval(String vInvoiceNum) {
        HashMap<String, String> result = new HashMap<>();
        vendorInvoiceReturnApproval = (VendorInvoiceReturnApproval[]) dataProvider.getData(String.valueOf(Ordersquery.VENDOR_INVOICE_RETURN_APPROVAL));
        for (VendorInvoiceReturnApproval vendorReturnApproval1 : vendorInvoiceReturnApproval) {
            vendorReturnApproval1.setInvoiceNum(vInvoiceNum);
        }

        Response response = RestResource.post(Route.returnApproval, vendorInvoiceReturnApproval);
        result.put("vendorInvoiceNum", response.path("RESPONSE_BODY.invoiceNum"));

        return result;

    }

}
