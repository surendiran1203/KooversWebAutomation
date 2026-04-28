package api.applicationApi;

import api.DataProvider;
import api.POJO.NinetyMinDelivery.NinetyMinDeliveryPOJO;
import api.POJO.NinetyMinDelivery.PosInvoiceItem;
import api.RestResource;
import api.Route;
import io.restassured.response.Response;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static api.RestResource.getCookieAndToken;

public class NinetyMinProduct {
    DataProvider dataProvider = new DataProvider();
    public NinetyMinDeliveryPOJO ninetyMinDeliveryPOJO = new NinetyMinDeliveryPOJO();
    public PosInvoiceItem posInvoiceItem = new PosInvoiceItem();

    public Map<String, String> getProductId() {
        String id = "";

        Map<String, String> data = getCookieAndToken();
        Response response;
        HashMap<String, String> result = new HashMap<>();
        Map<String, String> headers = new HashMap<>();
        ninetyMinDeliveryPOJO = (NinetyMinDeliveryPOJO) dataProvider
                .getData(String.valueOf(Ordersquery.NINETY_MIN_DELIVERY));
        ninetyMinDeliveryPOJO.setInvoiceDt(new RestResource().dbDateFormatter(LocalDate.now().toString()) + " "
                + new RestResource().currentLocalTime());
        ninetyMinDeliveryPOJO.setPymtDt(new RestResource().dbDateFormatter(LocalDate.now().toString()) + " "
                + new RestResource().currentLocalTime());
//        posInvoiceItem.setInvoiceDt(dbDateFormatter(LocalDate.now().toString()) + " " + currentLocalTime());
//        ArrayList<PosInvoiceItem> list1 = new ArrayList<>();
//        list1.add(posInvoiceItem);

        List<PosInvoiceItem> items = ninetyMinDeliveryPOJO.getPosInvoiceItems();
        if (!items.isEmpty()) {
            PosInvoiceItem item = items.get(0);
            item.setInvoiceDt(new RestResource().dbDateFormatter(LocalDate.now().toString()) + " "
                    + new RestResource().currentLocalTime());
        }

        try {


            response = RestResource.post(Route.ninetyMinDelivery, headers, ninetyMinDeliveryPOJO);
            result.put("id", response.path("RESPONSE_BODY.invoiceNum"));
            result.put("date", response.path("RESPONSE_BODY.invoiceDt"));
        } catch (Exception e) {
        }
        return result;
    }
}
