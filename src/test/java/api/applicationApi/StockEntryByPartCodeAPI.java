package api.applicationApi;

import api.DataProvider;
import api.POJO.MaterialManagement.AddStockEntryByPartCode;
import api.RestResource;
import api.Route;
import com.github.javafaker.Faker;
import io.restassured.response.Response;
import utilities.ConfigLoader;

import java.io.IOException;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

import static scenarios.stepDefinitions.CustomerVendordiscount.VendorPricelist.VendorPriceListStepDef.Vname;

public class StockEntryByPartCodeAPI {

    DataProvider dataProvider = new DataProvider();
    public AddStockEntryByPartCode addStockEntryByPartCode[];
    ConfigLoader cd = new ConfigLoader();

    public Map<String, String> addStockEntryByPartCode() throws IOException {

        Map<String, String> result = new HashMap<>();
        HashMap<String, String> headers = new HashMap<>();

        headers.put("content-type", "application/json");
        addStockEntryByPartCode = (AddStockEntryByPartCode[]) dataProvider
                .getData(String.valueOf(Ordersquery.CREATE_STOCKENTRYBYPARTCODE));

        for (AddStockEntryByPartCode addStockEntryByPartCode1 : addStockEntryByPartCode) {
            new CreateVendorAPI().createVendor();
            Vname = CreateVendorAPI.VRandomName;
            addStockEntryByPartCode1.setVendorName(Vname);
            cd.setProperty("stockentrypage.vendorname", Vname);
            addStockEntryByPartCode1.setVendorInvoiceNum(String.valueOf(new Faker().number().randomNumber(8, true)));
            addStockEntryByPartCode1.setVdrInvoiceDt(new RestResource().dbDateFormatter(LocalDate.now().toString())
                    + " " + new RestResource().currentLocalTime());

        }

        Response response = RestResource.post(Route.stockEntryByPartCode, headers, addStockEntryByPartCode);
        result.put("grnNumber", response.path("RESPONSE_BODY[0].batchId"));

        return result;
    }
}
