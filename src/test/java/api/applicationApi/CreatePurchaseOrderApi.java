package api.applicationApi;

import api.DataProvider;
import api.POJO.PurchaseOrder_Invoice.PurchaseOrderStockEntry;
import api.POJO.PurchasePojo.CreatePurchaseorder;
import api.RestResource;
import api.Route;
import com.github.javafaker.Faker;
import context.ScenarioContext;
import io.cucumber.java.it.Ma;
import io.restassured.response.Response;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static api.Route.addInventory;

public class CreatePurchaseOrderApi
{
    DataProvider dataProvider = new DataProvider();
    public CreatePurchaseorder createPurchaseorder;

    public Map<String, String> createPO_Order() {
        createPurchaseorder = (CreatePurchaseorder) dataProvider.getData(String.valueOf(Ordersquery.CREATE_PO_ORDER));
        createPurchaseorder.setPoDt(new RestResource().dbDateFormatter(LocalDate.now().toString()));
        createPurchaseorder.setPoApprovedDate(new RestResource().dbDateFormatter(LocalDate.now().toString()));

        Response response = RestResource.post(Route.purchaseorder, createPurchaseorder);
        Map<String, String> data = new HashMap<>();
        data.put("poNumber", response.path("RESPONSE_BODY.poNum"));
        data.put("poOrderItemId", response.path("RESPONSE_BODY.purchaseOrderItemsList[0].id"));
        data.put("poOrderId", response.path("RESPONSE_BODY.id"));
        return data;

    }

    public boolean addPoOrderStockToRack(String poOrderItemId, String poOrderId, ScenarioContext context) {
        PurchaseOrderStockEntry[] purchaseOrderStockEntries = (PurchaseOrderStockEntry[]) dataProvider
                .getData(String.valueOf(Ordersquery.PO_ORDER_STOCK_ENTRY));
        for (PurchaseOrderStockEntry purchaseOrderStockEntry : purchaseOrderStockEntries) {
            purchaseOrderStockEntry.setPurchaseOrderId(poOrderId);
            purchaseOrderStockEntry.setPurchaseOrderItemId(poOrderItemId);
            String rack = "01RCk" + new Faker().number().randomNumber(4, true);
            context.setRackNumber(rack);
            purchaseOrderStockEntry.setStockEntryRefId(String.valueOf(new Faker().number().randomNumber(6, true)));
            purchaseOrderStockEntry.setRackNumber(rack);
            purchaseOrderStockEntry.setVendorInvoiceNum(String.valueOf(new Faker().number().randomNumber(10, true)));
            purchaseOrderStockEntry.setVdrInvoiceDt(new RestResource().dbDateFormatter(LocalDate.now().toString()));
        }

        Response response = RestResource.post(Route.stockEntryByPartCode, purchaseOrderStockEntries);
        return response.statusCode() == 200;
    }

}
