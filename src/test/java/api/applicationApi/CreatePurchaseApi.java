package api.applicationApi;

import api.DataProvider;
import api.POJO.AddStockDiffCB.AddStockDiffC;
import api.POJO.Addstockpojo.AddStock;
import api.POJO.CreateVendorInvoiceDiffCB.CreateVendorInvoiceCB;
import api.POJO.PurchasePojo.CreatePurchaseorder;
import api.POJO.PurchasePojo.PurchaseOrderItemlist;
import api.POJO.ReturnApproveDiffCB.ReturnApproveVendor;
import api.POJO.VendorReturnApproval.VendorReturnApproval;
import api.POJO.Vendorinvoice.CreateVendorinvoice;
import api.POJO.Vendorinvoice.VendorInvoiceItemsList;
import api.RestResource;
import api.Route;
import com.github.javafaker.Faker;
import io.restassured.response.Response;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static api.RestResource.getCookieAndToken;

public class CreatePurchaseApi {
    DataProvider dataProvider = new DataProvider();
    public CreatePurchaseorder createPurchaseorder;
    public AddStock addStock[];
    public CreateVendorinvoice createVendorinvoice;
    public VendorReturnApproval vendorReturnApproval[];
    public AddStockDiffC addStockDiffC[];
    public CreateVendorInvoiceCB createVendorInvoiceCB;
    public ReturnApproveVendor returnApproveVendor[];
    public static final String vendorInvoiceNum = String.valueOf(new Faker().number().randomNumber(9, true));

    public Map<String, String> AddstockToPO(String ponum1, String purchaseorderid1) {
        HashMap<String, String> result = new HashMap<>();
        addStock = (AddStock[]) dataProvider.getData(String.valueOf(Ordersquery.CREATE_ADD_STOCK));
        for (AddStock addStock1 : addStock) {
            addStock1.setVdrInvoiceDt(new RestResource().dbDateFormatter(LocalDate.now().toString()));
            addStock1.setBatchGoodsReceivedDate(new RestResource().dbDateFormatter(LocalDate.now().toString()));
            addStock1.setVendorInvoiceNum(vendorInvoiceNum);
            System.out.println(vendorInvoiceNum);
        }
        RestResource.post(Route.addstock, addStock);
        Response response = RestResource.get(Route.getPurhaseOrderDetails + purchaseorderid1);
        result.put("vinvoicenum", response.path("RESPONSE_BODY[0].vendorInvoiceNum"));
        result.put("vendorname", response.path("RESPONSE_BODY[0].vendorName"));
        result.put("warehousename", response.path("RESPONSE_BODY[0].warehouseName"));
        result.put("grnnumber", response.path("RESPONSE_BODY[0].batchId"));
        result.put("vendorname", response.path("RESPONSE_BODY[0].vendorName"));

        System.out.println(result.put("vinvoicenum", response.path("RESPONSE_BODY[0].vendorInvoiceNum")));

        return result;
    }

    public Map<String, String> CreateVendorInvoice(String vinvoicenum, String name) {
        Map<String, String> data = getCookieAndToken();
        HashMap<String, String> result = new HashMap<>();
        Map<String, String> headers = new HashMap<>();
//        Response data = null;
        headers.put("Content-Type", "application/json");
        headers.put("Authorization", data.get("Token"));
        headers.put("Cookie", data.get("Cookie"));
        createVendorinvoice = (CreateVendorinvoice) dataProvider
                .getData(String.valueOf(Ordersquery.CREATE_VENDOR_INVOICE));
        createVendorinvoice.setInvoiceDt(new RestResource().dbDateFormatter(LocalDate.now().toString()));
        createVendorinvoice.setInvoiceNum(vinvoicenum);
        List<VendorInvoiceItemsList> items = createVendorinvoice.getVendorInvoiceItemsList();
        if (!items.isEmpty()) {
            VendorInvoiceItemsList item = items.get(0);
            item.setVendorName(name);
            item.setInvoiceNum(vinvoicenum);
        }
        Response response = RestResource.post(Route.createinvoice, headers, createVendorinvoice);
        result.put("invoicetype", response.path("RESPONSE_BODY.invoiceType"));
        result.put("invoiceDt", response.path("RESPONSE_BODY.invoiceDt"));
        result.put("invoicenum", response.path("RESPONSE_BODY.invoiceNum"));
        System.out.println(result.put("invoicenum", response.path("RESPONSE_BODY.invoiceNum")));

        return result;
    }

    public void createVendorReturnApproval(String invoicenum) {
        Map<String, String> data = getCookieAndToken();
        HashMap<String, String> result = new HashMap<>();
        Map<String, String> headers = new HashMap<>();

        headers.put("Content-Type", "application/json");
        headers.put("Authorization", data.get("Token"));
        headers.put("Cookie", data.get("Cookie"));
        vendorReturnApproval = (VendorReturnApproval[]) dataProvider
                .getData(String.valueOf(Ordersquery.VENDOR_RETURN_APPROVAL));
        for (VendorReturnApproval vendorReturnApproval1 : vendorReturnApproval) {
            vendorReturnApproval1.setApprovedDate(new RestResource().dbDateFormatter(LocalDate.now().toString()));
            vendorReturnApproval1.setInvoiceNum(invoicenum);
        }

        Response response = RestResource.post(Route.returnApproval, headers, vendorReturnApproval);
    }

    public Map<String, String> createPurchaseOrder()
    {

        HashMap<String, String> result = new HashMap<>();
        createPurchaseorder = (CreatePurchaseorder) dataProvider
                .getData(String.valueOf(Ordersquery.CREATE_PURCHASE_ORDER));
        createPurchaseorder.setPoApprovedDate(new RestResource().dbDateFormatter(LocalDate.now().toString()));
        createPurchaseorder.setPoDt(new RestResource().dbDateFormatter(LocalDate.now().toString()));
        List<PurchaseOrderItemlist> items = createPurchaseorder.getPurchaseOrderItemsList();
        if (!items.isEmpty()) {
            PurchaseOrderItemlist item = items.get(0);

        }
        Response response = RestResource.post(Route.purchaseorder,  createPurchaseorder);
        result.put("ponum", response.path("RESPONSE_BODY.poNum"));
        result.put("vendorname", response.path("RESPONSE_BODY.vendorName"));
        result.put("purchaseorderid", response.path("RESPONSE_BODY.id"));
        System.out.println(result.put("ponum", response.path("RESPONSE_BODY.purchaseOrderItemsList[0].poNum")));

        return result;

    }

    public Map<String, String> createPurchaseOrderDiffCB()
    {
        HashMap<String, String> result = new HashMap<>();
        createPurchaseorder = (CreatePurchaseorder) dataProvider
                .getData(String.valueOf(Ordersquery.DIFF_COMPANY_BRANCH));
        createPurchaseorder.setPoApprovedDate(new RestResource().dbDateFormatter(LocalDate.now().toString()));
        createPurchaseorder.setPoDt(new RestResource().dbDateFormatter(LocalDate.now().toString()));;
        List<PurchaseOrderItemlist> items = createPurchaseorder.getPurchaseOrderItemsList();
        if (!items.isEmpty()) {
            PurchaseOrderItemlist item = items.get(0);
        }
        Response response = RestResource.post(Route.purchaseorder, createPurchaseorder);
        result.put("ponum1", response.path("RESPONSE_BODY.poNum"));
        result.put("vendorname", response.path("RESPONSE_BODY.vendorName"));
        result.put("purchaseorderid1", response.path("RESPONSE_BODY.id"));
        result.put("purchaseorderid", response.path("RESPONSE_BODY.id"));
        result.put("purchaseOrderItemID", response.path("RESPONSE_BODY.purchaseOrderItemsList[0].id"));
        return result;

    }

    public Map<String, String> AddstockToPODiffCB(String purchaseorderid,String poitemsId) {
        HashMap<String, String> result = new HashMap<>();
        addStockDiffC = (AddStockDiffC[]) dataProvider.getData(String.valueOf(Ordersquery.ADD_STOCK_DIFF_CB));

        for (AddStockDiffC addStockc : addStockDiffC) {
            addStockc.setVdrInvoiceDt(new RestResource().dbDateFormatter(LocalDate.now().toString()));
            addStockc.setBatchGoodsReceivedDate(new RestResource().dbDateFormatter(LocalDate.now().toString()));
            addStockc.setVendorInvoiceNum(vendorInvoiceNum);
            addStockc.setPurchaseOrderId(purchaseorderid);
            addStockc.setPurchaseOrderItemId(poitemsId);
            System.out.println(vendorInvoiceNum);
        }

         RestResource.post(Route.addstock, addStockDiffC);
        Response response = RestResource.get(Route.getPurhaseOrderDetails + purchaseorderid);
        result.put("vinvoicenum", response.path("RESPONSE_BODY[0].vendorInvoiceNum"));
        result.put("vendorname", response.path("RESPONSE_BODY[0].vendorName"));
        result.put("warehousename", response.path("RESPONSE_BODY[0].warehouseName"));
        result.put("grnnumber", response.path("RESPONSE_BODY[0].batchId"));
        return result;
    }

    public Map<String, String> CreateVendorInvoiceWithDiffCB(String vinvoicenum, String grnnumber) {
        HashMap<String, String> result = new HashMap<>();
        createVendorInvoiceCB = (CreateVendorInvoiceCB) dataProvider
                .getData(String.valueOf(Ordersquery.CREATE_VENDOR_INVOCIE_DIFF_CB));
        createVendorInvoiceCB.setInvoiceDt(new RestResource().dbDateFormatter(LocalDate.now().toString()));
        createVendorInvoiceCB.setInvoiceNum(vinvoicenum);
        createVendorInvoiceCB.setGrnNumber(grnnumber);
//        for(CreateVendorInvoiceCB createVendorInvoiceCB1:createVendorInvoiceCB){
//        createVendorInvoiceCB1.setInvoiceDt(new RestResource().dbDateFormatter(LocalDate.now().toString()));
//        createVendorInvoiceCB1.setInvoiceNum(vinvoicenum);
//        }
        List<api.POJO.CreateVendorInvoiceDiffCB.VendorInvoiceItemsList> items = createVendorInvoiceCB
                .getVendorInvoiceItemsList();
        if (!items.isEmpty()) {
            api.POJO.CreateVendorInvoiceDiffCB.VendorInvoiceItemsList item = items.get(0);
            item.setInvoiceNum(vinvoicenum);
        }

        Response response = RestResource.post(Route.createinvoice, createVendorInvoiceCB);
        result.put("invoicetype", response.path("RESPONSE_BODY.invoiceType"));
        result.put("invoiceDt", response.path("RESPONSE_BODY.invoiceDt"));
        result.put("invoicenum", response.path("RESPONSE_BODY.invoiceNum"));
        System.out.println(result.put("invoicenum", response.path("RESPONSE_BODY.invoiceNum")));

        return result;
    }

    public void VendorReturnApprovalDiffCB(String invoicenum) {
        Map<String, String> data = getCookieAndToken();
        HashMap<String, String> result = new HashMap<>();
        Map<String, String> headers = new HashMap<>();
//        Response data = null;
        headers.put("Content-Type", "application/json");
        headers.put("Authorization", data.get("Token"));
        headers.put("Cookie", data.get("Cookie"));
        returnApproveVendor = (ReturnApproveVendor[]) dataProvider
                .getData(String.valueOf(Ordersquery.RETURN_APPROVE_DIFF_CB));
        for (ReturnApproveVendor returnApproveVendor1 : returnApproveVendor) {
            returnApproveVendor1.setApprovedDate(new RestResource().dbDateFormatter(LocalDate.now().toString()));
            returnApproveVendor1.setInvoiceNum(invoicenum);
        }

        Response response = RestResource.post(Route.returnApproval, headers, returnApproveVendor);
    }
}
