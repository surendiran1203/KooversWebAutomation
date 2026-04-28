package api.applicationApi;

import api.DataProvider;
import api.POJO.InsuranceSalesOrder.CreateInsuranceSalesOrder;
import api.POJO.InsuranceSalesOrder.SalesOrderItem;
import api.POJO.Insurance_Invoice.CreateInsuranceOrder;
import api.POJO.Insurance_Invoice.PosOrderItem;
import api.POJO.PartsNewOrder.CreatePartsNewOrder;
import api.POJO.PartsNewOrder.PartsOrderItem;
import api.POJO.ReturnOrderItem;
import api.POJO.UpdatePartsOrder.UpdatePartOrder;
import api.RestResource;
import api.Route;
import com.github.javafaker.Faker;
import context.ScenarioContext;
import dbhelper.Queries;
import io.restassured.response.Response;
import org.testng.Assert;
import runner.FailedCasesTestRunner;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ApiRegression {
    DataProvider dataProvider = new DataProvider();

    public Map<String, String> createPartsOrder(Map<String, String> data1) {

        Map<String, String> result = new HashMap<>();

        CreatePartsNewOrder createPartsNewOrder = (CreatePartsNewOrder) dataProvider
                .getData(String.valueOf(Ordersquery.CREATE_PARTS_ORDER_TOYOTA_ENGIN_OIL_FOR_PO_ORDER));

        createPartsNewOrder.setOrderDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
        createPartsNewOrder.setEtaDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
        createPartsNewOrder
                .setOrderEnqConfirmedDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
        createPartsNewOrder.setCustomerName(dataProvider.getJsonData("CREDIT_NO_LOCK_CUSTOMER_NAME"));
        createPartsNewOrder.setBtobCustomerId(dataProvider.getJsonData("CREDIT_NO_LOCK_CUSTOMER_BTOB_ID"));
        createPartsNewOrder.setCustomerId(dataProvider.getJsonData("CREDIT_NO_LOCK_CUSTOMER_BTOB_ID"));
        createPartsNewOrder.setCustomerCode(dataProvider.getJsonData("CREDIT_NO_LOCK_CUSTOMER_CODE"));

        List<PartsOrderItem> items = createPartsNewOrder.getPosOrderItems();
        if (!items.isEmpty()) {
            PartsOrderItem item = items.get(0);
            item.setOrderDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
            item.setEtaDate(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
            item.setBtobCustomerId(dataProvider.getJsonData("CREDIT_NO_LOCK_CUSTOMER_BTOB_ID"));
            item.setCustomerCode(dataProvider.getJsonData("CREDIT_NO_LOCK_CUSTOMER_CODE"));
        }

        Response response = RestResource.post(Route.createPartsOrder, createPartsNewOrder);

        result.put("orderNo", response.path("RESPONSE_BODY.orderNum"));
        result.put("orderId", response.path("RESPONSE_BODY.id"));
        result.put("customerid", response.path("RESPONSE_BODY.customerId"));
        result.put("statuscode", String.valueOf(response.statusCode()));
        System.out.println(result.put("orderNo", response.path("RESPONSE_BODY.orderNum")));
        return result;

    }

    public Map<String, String> createEstimateOrder(Map<String, String> data1) {
        CreateInsuranceSalesOrder createEstimateOrder = (CreateInsuranceSalesOrder) dataProvider
                .getData(String.valueOf(Ordersquery.CREATE_ESTIMATE_ORDER));
        createEstimateOrder.setCustomerName(dataProvider.getJsonData("CREDIT_NO_LOCK_CUSTOMER_NAME"));
        createEstimateOrder.setCustomerId(dataProvider.getJsonData("CREDIT_NO_LOCK_CUSTOMER_BTOB_ID"));
        createEstimateOrder.setBtobCustomerId(dataProvider.getJsonData("CREDIT_NO_LOCK_CUSTOMER_BTOB_ID"));
        createEstimateOrder.setSoDt(new RestResource().dbDateFormatter(LocalDate.now().toString()));

        ArrayList<SalesOrderItem> estimateItems = createEstimateOrder.getSalesOrderItems();
        if (estimateItems != null) {
            SalesOrderItem item = estimateItems.get(0);
            item.setBtobCustomerId(dataProvider.getJsonData("CREDIT_NO_LOCK_CUSTOMER_BTOB_ID"));
            item.setCustomerName(dataProvider.getJsonData("CREDIT_NO_LOCK_CUSTOMER_NAME"));
            item.setSoDt(new RestResource().dbDateFormatter(LocalDate.now().toString()));
            item.setCustomerCode(dataProvider.getJsonData("CREDIT_NO_LOCK_CUSTOMER_CODE"));

        }

        createEstimateOrder.setCustomerCode(dataProvider.getJsonData("CREDIT_NO_LOCK_CUSTOMER_CODE"));

        Response response = RestResource.post(Route.createOrder, createEstimateOrder);

        Map<String, String> result = new HashMap<>();
        result.put("soItemID", response.path("RESPONSE_BODY.salesOrderItems[0].id"));
        result.put("SoID", response.path("RESPONSE_BODY.id"));
        result.put("customerID", response.path("RESPONSE_BODY.btobCustomerId"));
        result.put("statusCode", String.valueOf(response.statusCode()));
        result.put("price", response.path("RESPONSE_BODY.salesOrderItems[0].maxRetailPrice"));

        return result;

    }

    public Map<String, String> confirmOrder(String soItemId, String soID, Map<String, String> data1,
            ScenarioContext scenarioContext) {
        scenarioContext.setEnqNumber(String.valueOf(new Faker().number().randomNumber(6, true)));
        String number = scenarioContext.getEnqNumber();
        CreateInsuranceOrder createInsuranceOrder = (CreateInsuranceOrder) dataProvider
                .getData(String.valueOf(Ordersquery.CONFIRM_ESTIMATE_ORDER));

        createInsuranceOrder.setOrderDt(new RestResource().dbDateFormatter(LocalDate.now().toString()));
        createInsuranceOrder.setCustomerName(dataProvider.getJsonData("CREDIT_NO_LOCK_CUSTOMER_NAME"));
        createInsuranceOrder.setCustomerId(dataProvider.getJsonData("CREDIT_NO_LOCK_CUSTOMER_BTOB_ID"));
        createInsuranceOrder.setBtobCustomerId(dataProvider.getJsonData("CREDIT_NO_LOCK_CUSTOMER_BTOB_ID"));

        ArrayList<PosOrderItem> items = createInsuranceOrder.getPosOrderItems();
        if (items != null) {
            PosOrderItem item = items.get(0);
            item.setBtobCustomerId(dataProvider.getJsonData("CREDIT_NO_LOCK_CUSTOMER_BTOB_ID"));
            item.setSoItemId(soItemId);
            item.setCustomerCode(dataProvider.getJsonData("CREDIT_NO_LOCK_CUSTOMER_CODE"));
            item.setOrderEnqNum(number);
            item.setOrderDt(new RestResource().dbDateFormatter(LocalDate.now().toString()));

        }
        createInsuranceOrder.setOrderEnqNum(number);
        createInsuranceOrder.setSoId(soID);
        createInsuranceOrder.setCustomerCode(dataProvider.getJsonData("CREDIT_NO_LOCK_CUSTOMER_CODE"));

        Response response = RestResource.post(Route.confirmOrder, createInsuranceOrder);
        Map<String, String> result = new HashMap<>();
        result.put("orderNum", response.path("RESPONSE_BODY.orderNum"));
        result.put("orderId", response.path("RESPONSE_BODY.id"));
        result.put("customerId", response.path("RESPONSE_BODY.btobCustomerId"));
        result.put("soItemId", response.path("RESPONSE_BODY.posOrderItems[0].soItemId"));
        result.put("orderEnqNum", response.path("RESPONSE_BODY.posOrderItems[0].orderEnqNum"));
        result.put("soId", response.path("RESPONSE_BODY.soId"));
        result.put("price", response.path("RESPONSE_BODY.posOrderItems[0].maxRetailPrice"));

        return result;

    }

    public Map<String, String> updateConfirmOrder(String soItemId, String soID, Map<String, String> data1,
            ScenarioContext scenarioContext) {
        scenarioContext.setEnqNumber(String.valueOf(new Faker().number().randomNumber(6, true)));
        String number = scenarioContext.getEnqNumber();
        UpdatePartOrder createInsuranceOrder = (UpdatePartOrder) dataProvider
                .getData(String.valueOf(Ordersquery.UPDATE_CONFIRM_ORDER));

        createInsuranceOrder.setOrderDt(new RestResource().dbDateFormatter(LocalDate.now().toString()));
        createInsuranceOrder.setCustomerName(dataProvider.getJsonData("CREDIT_NO_LOCK_CUSTOMER_NAME"));
        createInsuranceOrder.setCustomerId(dataProvider.getJsonData("CREDIT_NO_LOCK_CUSTOMER_BTOB_ID"));
        createInsuranceOrder.setBtobCustomerId(dataProvider.getJsonData("CREDIT_NO_LOCK_CUSTOMER_BTOB_ID"));

        ArrayList<api.POJO.UpdatePartsOrder.PosOrderItem> items = createInsuranceOrder.getPosOrderItems();
        if (items != null) {
            api.POJO.UpdatePartsOrder.PosOrderItem item1 = items.get(0);
            item1.setBtobCustomerId(dataProvider.getJsonData("CREDIT_NO_LOCK_CUSTOMER_BTOB_ID"));
            item1.setSoItemId(soItemId);
            item1.setCustomerCode(dataProvider.getJsonData("CREDIT_NO_LOCK_CUSTOMER_CODE"));
            item1.setOrderEnqNum(number);
            item1.setOrderDt(new RestResource().dbDateFormatter(LocalDate.now().toString()));

            api.POJO.UpdatePartsOrder.PosOrderItem item2 = items.get(1);
            item2.setBtobCustomerId(dataProvider.getJsonData("CREDIT_NO_LOCK_CUSTOMER_BTOB_ID"));
            item2.setSoItemId(soItemId);
            item2.setCustomerCode(dataProvider.getJsonData("CREDIT_NO_LOCK_CUSTOMER_CODE"));
            item2.setOrderEnqNum(number);
            item2.setOrderDt(new RestResource().dbDateFormatter(LocalDate.now().toString()));

        }
        createInsuranceOrder.setOrderEnqNum(number);
        createInsuranceOrder.setSoId(soID);
        createInsuranceOrder.setCustomerCode(dataProvider.getJsonData("CREDIT_NO_LOCK_CUSTOMER_CODE"));

        Response response = RestResource.post(Route.updatePartsOrder, createInsuranceOrder);
        Map<String, String> result = new HashMap<>();
        result.put("orderNum", response.path("RESPONSE_BODY.orderNum"));
        result.put("orderId", response.path("RESPONSE_BODY.id"));
        result.put("customerId", response.path("RESPONSE_BODY.btobCustomerId"));
        result.put("soItemId", response.path("RESPONSE_BODY.posOrderItems[0].soItemId"));
        result.put("orderEnqNum", response.path("RESPONSE_BODY.posOrderItems[0].orderEnqNum"));
        result.put("soId", response.path("RESPONSE_BODY.soId"));
        result.put("price", response.path("RESPONSE_BODY.posOrderItems[0].maxRetailPrice"));

        return result;

    }

    public boolean returnItem(String orderItemId) {
        ReturnOrderItem returnOrderItem = (ReturnOrderItem) dataProvider
                .getData(String.valueOf(Ordersquery.RETURN_ORDER_ITEM));

        returnOrderItem.setId(orderItemId);
        returnOrderItem.setReturnRackNumber("Su-1");

        Response response = RestResource.post(Route.returnItem, returnOrderItem);

        if (response.statusCode() == 200) {
            return true;
        } else {
            return false;
        }
    }

    public boolean verifyByOrderId(String orderId) {

        Response response = RestResource.get(String.format(Route.findByOrderId, orderId));

        if (response.path("RESPONSE_BODY.id").equals(orderId)) {
            return true;
        } else {
            return false;
        }

    }

    public boolean dateSearchInvoice() {
        try {
            String path = "/posOrder/getOrderListByCustomer/cb0001//03-07-2025/03-07-2025////KARNATAKA";

            String encodedPath = URLEncoder.encode(path, StandardCharsets.UTF_8.toString()).replaceAll("\\+", "%20") // Fix
                                                                                                                     // space
                                                                                                                     // encoding
                    .replaceAll("%2F", "/");

            Response response = RestResource.get(path);
            response.then().log().all();
            if (response.path("RESPONSE_BODY[0].id") != null) {
                return true;
            } else {
                return false;
            }

        } catch (Exception e) {
            return false;
        }
    }

}
