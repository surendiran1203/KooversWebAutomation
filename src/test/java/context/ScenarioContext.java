package context;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.restassured.response.Response;
import lombok.*;

import java.util.Map;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@JsonIgnoreProperties
public class ScenarioContext {
    public Map<String, String> igstCreditLockCustomer;
    public Map<String, String> cgstCreditLockCustomer;
    public Map<String, String> cgstNoCreditLockCustomer;
    public Map<String, String> igstNoCreditLockCustomer;
    public String orderId;
    public String orderNo;
    public String addPurchaseOrderNum;
    public String customerStatus;
    public String customerID;
    public String customerCode;
    public String customerCity;
    public String conatctName;
    public String CommonItemsCreatedOrderNum;
    public String orderNumber;
    public String customerName;
    public String Estimateenquirynum;
    public String Estimateenquirynum1;
    public String SoNum;
    private Response createInvoiceResponse;
    public String orderIdVal;
    public String orderNum;
    public String ItemStatus;
    public String PosorderId;
    public String PosOrderNum;
    public String PosCustomer;
    public String orderId1;
    public String invoicenumberValue;
    public String creditNo;
    public String creditNumber;
    public String ninetyMinInvoiceNo;
    public String id;
    public String invoiceNo;
    public String invoiceNumberData;
    public String invoiceID;
    public String stockQtyValue;
    public String invoiceMrpAmount;
    public String ccode;
    public String cname;
    public String Orderno;
    public String rackNumber;
    public String enqNumber;
    public Map<String, String> estimateOrderData;
    public Map<String, String> customerWithStandingData;
    public String cusid;
    public String matCode;
    public String maxRetailPrice;
    public String stockTaxData;
    public String totalPriceValue;
    public String salesAnalystTodDiscValue;
}
