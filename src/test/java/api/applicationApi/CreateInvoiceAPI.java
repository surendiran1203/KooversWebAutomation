package api.applicationApi;

import api.DataProvider;
import api.POJO.CreateInvoiceKVCustomer.CreateInvoiceKvCustomers;
import api.POJO.Invoice.CreateInvoice;
import api.POJO.Invoice.PosInvoiceItem;
import api.POJO.PosInvoiceCreateOrder.CreateInvoiceOrder;
import api.POJO.PosInvoiceCreateOrder.PosOrderItem;
import api.RestResource;
import api.Route;
import io.cucumber.java.Scenario;
import io.restassured.response.Response;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static api.RestResource.getCookieAndToken;

public class CreateInvoiceAPI {
    DataProvider dataProvider = new DataProvider();
    public CreateInvoiceOrder createInvoiceOrder;
    public CreateInvoice createInvoice;
    public CreateInvoiceKvCustomers createInvoiceKvCustomers;
    public Scenario scenario;

    public Map<String, String> createOrder() {
        Map<String, String> data = getCookieAndToken();
        HashMap<String, String> result = new HashMap<>();
        Map<String, String> headers = new HashMap<>();
//        Response data = null;
        headers.put("Content-Type", "application/json");
        headers.put("Authorization", data.get("Token"));
        headers.put("Cookie", data.get("Cookie"));
        createInvoiceOrder = (CreateInvoiceOrder) dataProvider
                .getData(String.valueOf(Ordersquery.CREATE_INVOICE_ORDER));
        createInvoiceOrder.setOrderDt(new RestResource().dbDateFormatter(LocalDate.now().toString()) + " "
                + new RestResource().currentLocalTime());
        createInvoiceOrder.setEtaDt(new RestResource().dbDateFormatter(LocalDate.now().toString()) + " "
                + new RestResource().currentLocalTime());
        createInvoiceOrder.setOrderEnqConfirmedDt(new RestResource().dbDateFormatter(LocalDate.now().toString()) + " "
                + new RestResource().currentLocalTime());
        List<PosOrderItem> items = createInvoiceOrder.getPosOrderItems();
        if (!items.isEmpty()) {
            PosOrderItem item = items.get(0);
            item.setOrderDt(new RestResource().dbDateFormatter(LocalDate.now().toString()) + " "
                    + new RestResource().currentLocalTime());
        }
        Response response = RestResource.post(Route.partsorder, headers, createInvoiceOrder);
        result.put("orderNo", response.path("RESPONSE_BODY.orderNum"));
        result.put("orderId", response.path("RESPONSE_BODY.posOrderItems[0].orderId"));
        result.put("customerid", response.path("RESPONSE_BODY.customerId"));
        result.put("statuscode", String.valueOf(response.statusCode()));
        result.put("itemstatus", response.path("RESPONSE_BODY.itemStatus"));
        result.put("customername", response.path("RESPONSE_BODY.customerName"));
        System.out.println(result.put("orderNo", response.path("RESPONSE_BODY.orderNum")));
        return result;

    }

    public Map<String, String> createCreditLockInvoice(String orderId, String ordernumber) {
        Map<String, String> data = RestResource.getCookieAndToken();
        Map<String, String> result = new HashMap<>();
        Map<String, String> headers = new HashMap<>();
//        Response data = null;
        headers.put("Content-Type", "application/json");
        headers.put("Authorization", data.get("Token"));
        headers.put("Cookie", data.get("Cookie"));

        createInvoice = (CreateInvoice) dataProvider.getData(String.valueOf(Ordersquery.CREATE_INVOICE));
        createInvoice.setInvoiceDt(new RestResource().dbDateFormatter(LocalDate.now().toString()) + " "
                + new RestResource().currentLocalTime());
        createInvoice.setDeliveryDt(new RestResource().dbDateFormatter(LocalDate.now().toString()) + " "
                + new RestResource().currentLocalTime());
        List<PosInvoiceItem> items = createInvoice.getPosInvoiceItems();
        if (!items.isEmpty()) {
            PosInvoiceItem item = items.get(0);
            item.setOrderId(orderId);
            item.setOrderNum(ordernumber);
            item.setInvoiceDt(new RestResource().dbDateFormatter(LocalDate.now().toString()) + " "
                    + new RestResource().currentLocalTime());
        }

        Response response = RestResource.post(Route.invoice, headers, createInvoice);
        result.put("InvoiceorderId", response.path("RESPONSE_BODY.posInvoiceItems[0].orderId"));
        result.put("invoiceNumber", response.path("RESPONSE_BODY.posInvoiceItems[0].invoiceNum"));
        result.put("invoiceId", response.path("RESPONSE_BODY.posInvoiceItems[0].invoiceId"));
        result.put("orderNumber", response.path("RESPONSE_BODY.posInvoiceItems[0].orderNum"));
        System.out.println(result);

        return result;

    }

    public Map<String, String> createOrderKvCustomer(String customerName, String customerId) {
        HashMap<String, String> result = new HashMap<>();
        createInvoiceOrder = (CreateInvoiceOrder) dataProvider
                .getData(String.valueOf(Ordersquery.CREATE_INVOICE_ORDER_KV_CUSTOMER));
        createInvoiceOrder.setCustomerName(customerName);
        createInvoiceOrder.setCustomerId(customerId);
        createInvoiceOrder.setOrderDt(new RestResource().dbDateFormatter(LocalDate.now().toString()) + " "
                + new RestResource().currentLocalTime());
        createInvoiceOrder.setEtaDt(new RestResource().dbDateFormatter(LocalDate.now().toString()) + " "
                + new RestResource().currentLocalTime());

        createInvoiceOrder.setOrderEnqConfirmedDt(new RestResource().dbDateFormatter(LocalDate.now().toString()) + " "
                + new RestResource().currentLocalTime());
        List<PosOrderItem> items = createInvoiceOrder.getPosOrderItems();
        if (!items.isEmpty()) {
            PosOrderItem item = items.get(0);
            item.setOrderDt(new RestResource().dbDateFormatter(LocalDate.now().toString()) + " "
                    + new RestResource().currentLocalTime());
            item.setEtaDate(new RestResource().dbDateFormatter(LocalDate.now().toString()) + " "
                    + new RestResource().currentLocalTime());
        }

        Response response = RestResource.post(Route.partsorder, createInvoiceOrder);
        result.put("orderNo", response.path("RESPONSE_BODY.orderNum"));
        result.put("orderId", response.path("RESPONSE_BODY.posOrderItems[0].orderId"));
        result.put("customerid", response.path("RESPONSE_BODY.customerId"));
        result.put("statuscode", String.valueOf(response.statusCode()));
        result.put("itemstatus", response.path("RESPONSE_BODY.itemStatus"));
        result.put("customername", response.path("RESPONSE_BODY.customerName"));
        System.out.println(result.put("orderNo", response.path("RESPONSE_BODY.orderNum")));
        return result;
    }

    public Map<String, String> createInvoiceKvCust(String customerName, String custRegionCode, String orderId,
            String ordernumber) {
        Map<String, String> result = new HashMap<>();

        createInvoiceKvCustomers = (CreateInvoiceKvCustomers) dataProvider
                .getData(String.valueOf(Ordersquery.CREATE_INVOICE_KV_CUSTOMER));
        createInvoiceKvCustomers.setCustomerName(customerName);
        createInvoiceKvCustomers.setRegionCode(custRegionCode);
        ArrayList<api.POJO.CreateInvoiceKVCustomer.PosInvoiceItem> items = createInvoiceKvCustomers
                .getPosInvoiceItems();
        if (!items.isEmpty()) {
            api.POJO.CreateInvoiceKVCustomer.PosInvoiceItem item = items.get(0);
            item.setOrderId(orderId);
            item.setOrderNum(ordernumber);
        }

        Response response = RestResource.post(Route.posInvoiceV1, createInvoiceKvCustomers);
        result.put("invoiceNumber", response.path("RESPONSE_BODY.invoiceNum"));
        System.out.println("restedd" + result.put("invoiceNumber", response.path("RESPONSE_BODY.invoiceNum")));
        System.out.println(result);

        return result;

    }
}
