package api.applicationApi;

import api.DataProvider;
import api.POJO.AddInventory.AddInventory;
import api.POJO.CreatePartsNewOrder.CreatePartNewOrder;
import api.POJO.CreatePartsNewOrder.PosorderItem;
import api.POJO.DeliveryChallan.DeliveryChallans;
import api.POJO.PosInvoiceItem.PosInvoiceItem;
import api.POJO.PosInvoiceItem.PosInvoiceItems;

import api.RestResource;
import api.Route;
import io.restassured.response.Response;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DeliveryChallanAPI {
    DataProvider dataProvider = new DataProvider();
    public CreatePartNewOrder createPartsNewOrder;
    public AddInventory[] addInventory;
    public DeliveryChallans deliveryChallan;
    public PosInvoiceItems posInvoiceItems;

    public Map<String, String> createPartsOrder() {
        Map<String, String> data = RestResource.getCookieAndToken();
        Map<String, String> result = new HashMap<>();
        HashMap<String, String> headers = new HashMap<>();
        headers.put("authorization", data.get("Token"));
        headers.put("Cookie", data.get("Cookie"));
        headers.put("user-agent", "DTzzsSBD+sWVWz6/GUXmD/w283Q68LqYgt4dANUCJIfDcK+7YkI5m5HbgWyWjUuc");
        headers.put("Host", "192.168.1.136:5050");
        headers.put("content-type", "application/json");
        headers.put("referer", "http://192.168.1.136");

        createPartsNewOrder = (CreatePartNewOrder) dataProvider.getData(String.valueOf(Ordersquery.CREATE_PARTS_ORDER));
        createPartsNewOrder.setOrderDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
        createPartsNewOrder.setEtaDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
        createPartsNewOrder
                .setOrderEnqConfirmedDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());

        List<PosorderItem> items = createPartsNewOrder.getPosOrderItems();
        if (!items.isEmpty()) {
            PosorderItem item = items.get(0);
            item.setOrderDt(new RestResource().dbDateFormatter(LocalDate.now().toString()) + " "
                    + new RestResource().currentLocalTime());
        }

        Response response = RestResource.post(Route.createPartsOrder, headers, createPartsNewOrder);

        result.put("orderNo", response.path("RESPONSE_BODY.orderNum"));
        result.put("orderId", response.path("RESPONSE_BODY.id"));
        return result;

    }

    public Response addInventory() {
        Map<String, String> data = RestResource.getCookieAndToken();
        Map<String, String> result = new HashMap<>();
        HashMap<String, String> headers = new HashMap<>();
        headers.put("authorization", data.get("Token"));
        headers.put("Cookie", data.get("Cookie"));
        headers.put("user-agent", "DTzzsSBD+sWVWz6/GUXmD/w283Q68LqYgt4dANUCJIfDcK+7YkI5m5HbgWyWjUuc");
        headers.put("Host", "192.168.1.136:5050");
        headers.put("content-type", "application/json");
        headers.put("referer", "http://192.168.1.136");

        addInventory = (AddInventory[]) dataProvider.getData(String.valueOf(Ordersquery.ADD_INVENTORY));
        for (AddInventory newaddInventory : addInventory) {
            newaddInventory.setBatchGoodsReceivedDate(LocalDate.now().toString());
            newaddInventory.setVdrInvoiceDt(LocalDate.now().toString());
        }

        Response response = RestResource.post(Route.addInventory, headers, addInventory);
        return response;

    }

    public Map<String, String> Cgstsgst() {
        Map<String, String> data = RestResource.getCookieAndToken();
        Map<String, String> result = new HashMap<>();
        HashMap<String, String> headers = new HashMap<>();
        headers.put("authorization", data.get("Token"));
        headers.put("Cookie", data.get("Cookie"));
        headers.put("user-agent", "DTzzsSBD+sWVWz6/GUXmD/w283Q68LqYgt4dANUCJIfDcK+7YkI5m5HbgWyWjUuc");
        headers.put("Host", "192.168.1.136:5050");
        headers.put("content-type", "application/json");
        headers.put("referer", "http://192.168.1.136");

        posInvoiceItems = (PosInvoiceItems) dataProvider.getData(String.valueOf(Ordersquery.ADD_CGSTSGST_INVOICE));
        posInvoiceItems.setInvoiceDt(new RestResource().dbDateFormatter(LocalDate.now().toString()) + " "
                + new RestResource().currentLocalTime());
        posInvoiceItems.setDeliveryDt(new RestResource().dbDateFormatter(LocalDate.now().toString()) + " "
                + new RestResource().currentLocalTime());

        List<PosInvoiceItem> items = posInvoiceItems.getPosInvoiceItems();
        if (!items.isEmpty()) {
            PosInvoiceItem item = items.get(0);

            item.setInvoiceDt(new RestResource().dbDateFormatter(LocalDate.now().toString()) + " "
                    + new RestResource().currentLocalTime());

        }

        Response response = RestResource.post(Route.saveInvoice, headers, posInvoiceItems);
        result.put("invoicenum", response.path("RESPONSE_BODY.invoiceNum"));
        System.out.println("invoice num is :" + result.get("invoicenum"));
        return result;

    }

    public Map<String, String> deliveryChallan() {

        Map<String, String> result = new HashMap<>();
        HashMap<String, String> headers = new HashMap<>();

        headers.put("content-type", "application/json");

        deliveryChallan = (DeliveryChallans) dataProvider.getData(String.valueOf(Ordersquery.ADD_DELIVERY_CHALLAN));
        deliveryChallan.setInvoiceDt(new RestResource().dbDateFormatter(LocalDate.now().toString()) + " "
                + new RestResource().currentLocalTime());
        deliveryChallan.setDeliveryDt(new RestResource().dbDateFormatter(LocalDate.now().toString()) + " "
                + new RestResource().currentLocalTime());

        ArrayList<api.POJO.DeliveryChallan.PosInvoiceItem> items;
        items = deliveryChallan.getPosInvoiceItems();

        if (!items.isEmpty()) {
            api.POJO.DeliveryChallan.PosInvoiceItem item = items.get(0);
            item.setInvoiceDt(new RestResource().dbDateFormatter(LocalDate.now().toString()) + " "
                    + new RestResource().currentLocalTime());

        }

        Response response = RestResource.post(Route.deliveryChallan, headers, deliveryChallan);
        System.out.println("Delivery challan api is fired");
        result.put("invoicenum", response.path("RESPONSE_BODY.invoiceNum"));
        result.put("totalprice", response.path("RESPONSE_BODY.posInvoiceItems[0].totalPrice"));
        System.out.println("Delivery response :" + response.getBody().toString());
        System.out.println("invoice num is :" + result.get("invoicenum"));
        return result;

    }
}