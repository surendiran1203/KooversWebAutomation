package api.applicationApi;

import api.DataProvider;
import api.POJO.CreationVendor.VendorData;
import api.RestResource;
import api.Route;
import com.github.javafaker.Faker;
import io.restassured.response.Response;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

import static api.RestResource.getCookieAndToken;

public class CreateVendorAPI {
    DataProvider dataProvider = new DataProvider();
    public VendorData vendorData;
    public static String VRandomName = "";

    public Map<String, String> createVendor() {
        String VRandomName = "test" + new Faker().name().firstName() + "Vendor";
        this.VRandomName = VRandomName;
        HashMap<String, String> result = new HashMap<>();
        vendorData = (VendorData) dataProvider.getData(String.valueOf(Ordersquery.CREATE_VENDOR));
        vendorData.setRegisteredDate(new RestResource().dbDateFormatter(LocalDate.now().toString()) + " "
                + new RestResource().currentLocalTime());
        vendorData.setName(VRandomName);
        Response response = RestResource.post(Route.vendor, vendorData);
        result.put("vendorName",response.path("RESPONSE_BODY.name"));
        result.put("vendorId",response.path("RESPONSE_BODY.id"));
        result.put("vendorCode",response.path("RESPONSE_BODY.vendorCode"));

        return result;
    }
}
