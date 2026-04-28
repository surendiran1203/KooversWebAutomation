package api.applicationApi;

import api.DataProvider;
import api.POJO.PartsOder.CreatePosOrder;
import api.POJO.PartsOder.PartsOrderItem;
import api.POJO.PartsOrderTwoLineitems.CreatePosTwoLineitemOrder;
import api.POJO.PartsOrderTwoLineitems.PosOrderItems;
import api.RestResource;
import api.Route;
import io.restassured.response.Response;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static api.RestResource.getCookieAndToken;

public class CreateOrderCommonItemsApi {
    DataProvider dataProvider = new DataProvider();
    public CreatePosOrder createPosOrder;
    public CreatePosTwoLineitemOrder createPosTwoLineitemOrder;

    public Map<String, String> createOrderCommonItems(String name, String code, String cusid) {
        HashMap<String, String> result = new HashMap<>();
        createPosOrder = (CreatePosOrder) dataProvider.getData(String.valueOf(Ordersquery.CREATE_PARTSORDER));
        createPosOrder.setCustomerName(name);
        createPosOrder.setCustomerCode(code);
        createPosOrder.setCustomerId(cusid);
        createPosOrder.setOrderDt(new RestResource().dbDateFormatter(LocalDate.now().toString()) + " "
                + new RestResource().currentLocalTime());
        createPosOrder.setEtaDt((LocalDate.now()) + " " + new RestResource().currentLocalTime());
        createPosOrder.setOrderEnqConfirmedDt(new RestResource().dbDateFormatter(LocalDate.now().toString()) + " "
                + new RestResource().currentLocalTime());
        List<PartsOrderItem> items = createPosOrder.getPosOrderItems();
        if (!items.isEmpty()) {
            PartsOrderItem item = items.get(0);
            item.setOrderDt(LocalDate.now() + " " + new RestResource().currentLocalTime());
            item.setEtaDate(LocalDate.now() + " " + new RestResource().currentLocalTime());
        }
        Response response = RestResource.post(Route.partsorder,createPosOrder);
        result.put("orderNo", response.path("RESPONSE_BODY.orderNum"));
        result.put("orderId", response.path("RESPONSE_BODY.id"));
        result.put("customerid", response.path("RESPONSE_BODY.customerId"));
        result.put("statuscode", String.valueOf(response.statusCode()));
        System.out.println("Order num is " + result.put("orderId", response.path("RESPONSE_BODY.id")));
        System.out.println(result.put("orderNo", response.path("RESPONSE_BODY.orderNum")));
        return result;

    }

    public Map<String, String> createOrderTwoLineItems() {
        HashMap<String, String> result = new HashMap<>();
        createPosTwoLineitemOrder = (CreatePosTwoLineitemOrder) dataProvider
                .getData(String.valueOf(Ordersquery.CREATE_PARTSORDER_TWOITEMS));
        createPosTwoLineitemOrder.setOrderDt(new RestResource().dbDateFormatter(LocalDate.now().toString()) + " "
                + new RestResource().currentLocalTime());
        createPosTwoLineitemOrder.setEtaDt(LocalDate.now() + " " + new RestResource().currentLocalTime());
        createPosTwoLineitemOrder.setOrderEnqConfirmedDt(new RestResource().dbDateFormatter(LocalDate.now().toString())
                + " " + new RestResource().currentLocalTime());
        List<PosOrderItems> items = createPosTwoLineitemOrder.getPosOrderItems();
        if (!items.isEmpty()) {
            PosOrderItems item = items.get(0);
            item.setOrderDt(LocalDate.now() + " " + new RestResource().currentLocalTime());
            item.setEtaDate(LocalDate.now() + " " + new RestResource().currentLocalTime());
            PosOrderItems item1 = items.get(1);
            item1.setOrderDt(LocalDate.now() + " " + new RestResource().currentLocalTime());
            item1.setEtaDate(LocalDate.now() + " " + new RestResource().currentLocalTime());

        }
        Response response = RestResource.post(Route.partsorder,createPosTwoLineitemOrder);
        result.put("orderNo", response.path("RESPONSE_BODY.orderNum"));
        result.put("orderId", response.path("RESPONSE_BODY.id"));
        result.put("customerid", response.path("RESPONSE_BODY.customerId"));
        result.put("statuscode", String.valueOf(response.statusCode()));
        System.out.println(result.put("orderNo", response.path("RESPONSE_BODY.orderNum")));
        return result;

    }

}
