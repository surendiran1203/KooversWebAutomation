package api.applicationApi;

import api.DataProvider;
import api.POJO.PartsOder.CreatePosOrder;
import api.POJO.PartsOder.PartsOrderItem;
import api.RestResource;
import api.Route;
import com.github.javafaker.Faker;
import io.restassured.response.Response;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static api.RestResource.getCookieAndToken;

public class PartsOrderApi {

    DataProvider dataProvider = new DataProvider();
    public CreatePosOrder createPosOrder;
    String ename = String.valueOf(new Faker().number().randomNumber(9, true));

    public Map<String, String> createPartsOrder() {
        HashMap<String, String> result = new HashMap<>();

        createPosOrder = (CreatePosOrder) dataProvider.getData(String.valueOf(Ordersquery.CREATE_PARTSORDER));
        createPosOrder.setOrderDt(new RestResource().dbDateFormatter(LocalDate.now().toString()) + " "
                + new RestResource().currentLocalTime());
        createPosOrder.setEtaDt((LocalDate.now()) + " " + new RestResource().currentLocalTime());
        createPosOrder.setOrderEnqConfirmedDt(new RestResource().dbDateFormatter(LocalDate.now().toString()) + " "
                + new RestResource().currentLocalTime());
        createPosOrder.setOrderEnqNum(ename);
        List<PartsOrderItem> items = createPosOrder.getPosOrderItems();
        if (!items.isEmpty()) {
            PartsOrderItem item = items.get(0);
            item.setOrderDt(new RestResource().dbDateFormatter(LocalDate.now().toString()) + " "
                    + new RestResource().currentLocalTime());
            item.setEtaDate(LocalDate.now() + " " + new RestResource().currentLocalTime());
        }
        Response response = RestResource.post(Route.partsorder,createPosOrder);
        result.put("orderNo", response.path("RESPONSE_BODY.orderNum"));
        result.put("orderId", response.path("RESPONSE_BODY.id"));
        result.put("customerid", response.path("RESPONSE_BODY.customerId"));
        result.put("statuscode", String.valueOf(response.statusCode()));
        result.put("itemstatus", response.path("RESPONSE_BODY.itemStatus"));
        result.put("Enqnum", response.path("RESPONSE_BODY.orderEnqNum"));
        System.out.println(result.put("orderNo", response.path("RESPONSE_BODY.orderNum")));
        return result;

    }
}
