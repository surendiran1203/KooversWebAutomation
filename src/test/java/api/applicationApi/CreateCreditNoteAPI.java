package api.applicationApi;

import api.DataProvider;
import api.POJO.CreateCreditNote.CreateCreditNote;
import api.POJO.CreateCreditNote.PosInvoiceItem;
import api.RestResource;
import api.Route;
import io.restassured.response.Response;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import static api.RestResource.getCookieAndToken;

public class CreateCreditNoteAPI {

    DataProvider dataProvider = new DataProvider();
    public CreateCreditNote createCreditNote;

    public Map<String, String> createCreditNote(String inVoiceNo) {
        HashMap<String, String> result = new HashMap<>();
        createCreditNote = (CreateCreditNote) dataProvider.getData(String.valueOf(Ordersquery.CREATE_CREDIT_NOTE));
        createCreditNote.setRefInvoiceNum(inVoiceNo);
        ArrayList<PosInvoiceItem> items = createCreditNote.getPosInvoiceItems();
        if (!items.isEmpty()) {
            PosInvoiceItem item = items.get(0);
        }
        Response response = RestResource.post(Route.addCreditNote, createCreditNote);
        result.put("invoiceNum", response.path("RESPONSE_BODY.posInvoiceItems[0].refInvoiceNum"));
        result.put("refInvoiceNum", response.path("RESPONSE_BODY.refInvoiceNum"));
        System.out.println(result.put("invoiceNum", response.path("RESPONSE_BODY.posInvoiceItems[0].refInvoiceNum")));

        return result;

    }
}
