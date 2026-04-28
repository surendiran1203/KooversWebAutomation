package api.applicationApi;

import api.DataProvider;
import api.POJO.DebitNote.CreateDebitNote;
import api.POJO.DebitNote.VendorInvoiceItemsList;
import api.RestResource;
import api.Route;
import io.restassured.response.Response;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import static api.RestResource.getCookieAndToken;

public class CreateDebitNoteAPI {
    DataProvider dataProvider = new DataProvider();
    public CreateDebitNote createDebitNote;

    public Map<String, String> createDebitNote(String inVoiceNo) {
        HashMap<String, String> result = new HashMap<>();
        createDebitNote = (CreateDebitNote) dataProvider.getData(String.valueOf(Ordersquery.CREATE_DEBIT_NOTE));
        createDebitNote.setInvoiceNum(inVoiceNo);
        createDebitNote.setRefInvoiceDt(new RestResource().dbDateFormatter(LocalDate.now().toString()) + " "
                + new RestResource().currentLocalTime());

        ArrayList<VendorInvoiceItemsList> items = createDebitNote.getVendorInvoiceItemsList();
        if (!items.isEmpty()) {
            VendorInvoiceItemsList item = items.get(0);

        }
        Response response = RestResource.post(Route.saveDebitNote, createDebitNote);
        result.put("invoiceNum", response.path("RESPONSE_BODY.invoiceNum"));

        System.out.println(result.put("invoiceNum", response.path("RESPONSE_BODY.invoiceNum")));

        return result;

    }
}
