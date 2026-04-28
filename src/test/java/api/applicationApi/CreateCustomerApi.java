package api.applicationApi;

import api.DataProvider;
import api.POJO.CreteCustomer.CreateCustomer;
import api.RestResource;
import api.Route;
import com.github.javafaker.Faker;
import io.restassured.response.Response;

import java.util.HashMap;
import java.util.Map;

import static api.RestResource.getCookieAndToken;

public class CreateCustomerApi {
    DataProvider dataProvider = new DataProvider();
    public CreateCustomer createCustomer;
    public static String Cname = "";

    public Map<String, String> createCustomer() {
        Cname = "test" + new Faker().name().firstName() + "Gentest";
        Map<String, String> result = new HashMap<>();
        createCustomer = (CreateCustomer) dataProvider.getData(String.valueOf(Ordersquery.CREATE_CUSTOMER));
        createCustomer.setName(Cname);

        Response response = RestResource.post(Route.customer,createCustomer);
        result.put("registerdate", response.path("RESPONSE_BODY.registeredDate"));
        result.put("customername", response.path("RESPONSE_BODY.name"));
        result.put("customercode", response.path("RESPONSE_BODY.customerCode"));
        result.put("cusid", response.path("RESPONSE_BODY.id"));
        return result;

    }

    public Map<String, String> createKrsvCustomer() {
        Cname = new Faker().name().firstName() + "Gentest";
        Map<String, String> result = new HashMap<>();
        createCustomer = (CreateCustomer) dataProvider.getData(String.valueOf(Ordersquery.CREATE_CUSTOMER));
        createCustomer.setName(Cname);
        createCustomer.setRegion("KARNATAKA");
        createCustomer.setRegionCode("KA");
        createCustomer.setKCategory("KOOVERS BRANCH");
        createCustomer.setCustomerType("KOOVERS BRANCH");
        createCustomer.setCity("Bengaluru");
        createCustomer.setState("Karnataka");

        Response response = RestResource.post(Route.customer,createCustomer);
        result.put("registerdate", response.path("RESPONSE_BODY.registeredDate"));
        result.put("customername", response.path("RESPONSE_BODY.name"));
        result.put("customercode", response.path("RESPONSE_BODY.customerCode"));
        result.put("customerId", response.path("RESPONSE_BODY.customerId"));
        result.put("regioncode", response.path("RESPONSE_BODY.customerId"));
        return result;

    }

}
