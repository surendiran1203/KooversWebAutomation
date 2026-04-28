package api.applicationApi;

import api.DataProvider;
import api.POJO.*;
import api.POJO.AddInventory.AddInventory;
import api.POJO.CreateCustomer_CreditLock.Customer;
import api.POJO.CreditNote.CreateInvoiceForCreditNote;
import api.POJO.Insurance_Invoice.CreateInsuranceOrder;
import api.POJO.Insurance_Invoice.PosOrderItem;
import api.POJO.Invoice.AddCustomerPriceList;
import api.POJO.Invoice.CreateInvoice;
import api.POJO.Invoice.MatStockIssueList;
import api.POJO.Invoice.PosInvoiceItem;
import api.POJO.PartsNewOrder.CreatePartsNewOrder;
import api.POJO.PartsNewOrder.PartsOrderItem;
import api.RestResource;
import api.Route;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.javafaker.Faker;
import constants.Environment;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import pages.BasePage;
import utilities.ConfigLoader;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.util.*;

public class InvoiceApi {
    DataProvider dataProvider = new DataProvider();
    public CreatePartsNewOrder createPartsNewOrder;
    public CreateInsuranceOrder createInsuranceOrder;
    public CreateInvoice invoice;
    public AddInventory[] addInventory;
    public ReturnOrder[] returnOrder;
    public ApproveReturn[] approveReturns;
    public AddIGST_Inventory[] addIGSTInventories;
    public RestResource restResource = new RestResource();

    private Orders orders;
    private BasePage basePage;
    private ConfigLoader properties = new ConfigLoader();

    public boolean verifyProductCode(String code) {

        Map<String, String> result = new HashMap<>();

        Response response = RestResource.get(Route.productCodeCheck, code);

        result.put("code", response.path("ESPONSE_BODY[0].matCode"));
        response.path("material", response.path("RESPONSE_BODY[0].materialName"));

        if (result.get("code") != null && result.get("material") != null) {
            return true;
        }
        return false;

    }

    public Map<String,String> createInvoiceForMultipleOrder()
    {
        Map<String,String> result = new HashMap<>();
        CreateInvoiceForCreditNote createInvoiceForCreditNote = new CreateInvoiceForCreditNote();
        DataProvider data = new DataProvider();

        createInvoiceForCreditNote = (CreateInvoiceForCreditNote) dataProvider.getData(String.valueOf(Ordersquery.CREATE_INVOICE_CREDITNOTE));
        createInvoiceForCreditNote.setCustomerName(data.getJsonData("CREDIT_NO_LOCK_CUSTOMER_NAME"));
        createInvoiceForCreditNote.setBtobCustomerId(data.getJsonData("CREDIT_NO_LOCK_CUSTOMER_BTOB_ID"));
        createInvoiceForCreditNote.setCustomerId(data.getJsonData("CREDIT_NO_LOCK_CUSTOMER_BTOB_ID"));
        createInvoiceForCreditNote.setCustomerCode(data.getJsonData("CREDIT_NO_LOCK_CUSTOMER_CODE"));

        ArrayList<api.POJO.CreditNote.PosInvoiceItem> items = createInvoiceForCreditNote.getPosInvoiceItems();
        if (!items.isEmpty()) {
            api.POJO.CreditNote.PosInvoiceItem item = items.get(0);

            item.setCustomerCode(data.getJsonData("CREDIT_NO_LOCK_CUSTOMER_CODE"));

        }

        if (!items.isEmpty()) {
            api.POJO.CreditNote.PosInvoiceItem item = items.get(1);
            item.setCustomerCode(data.getJsonData("CREDIT_NO_LOCK_CUSTOMER_CODE"));

        }

        Response response = RestResource.post(Route.convertHoldToInvoice, createInvoiceForCreditNote);

        result.put("invoiceNumber", response.path("RESPONSE_BODY.invoiceNum"));
        result.put("InvoiceId",response.path("RESPONSE_BODY.posInvoiceItems[0].invoiceId"));
        return result;




    }

    public Map<String, String> orderForDeliveryChallan(Map<String, String> data) {

        Map<String, String> result = new HashMap<>();

        createPartsNewOrder = (CreatePartsNewOrder) dataProvider.getData(String.valueOf(Ordersquery.NO_CREDIT_LOCK));
        createPartsNewOrder.setOrderDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
        createPartsNewOrder.setEtaDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
        createPartsNewOrder
                .setOrderEnqConfirmedDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
        createPartsNewOrder.setCustomerName(data.get("CREDIT_NO_LOCK_CUSTOMER_NAME"));
        createPartsNewOrder.setBtobCustomerId(data.get("CREDIT_NO_LOCK_CUSTOMER_BTOB_ID"));
        createPartsNewOrder.setCustomerId(data.get("CREDIT_NO_LOCK_CUSTOMER_BTOB_ID"));
        createPartsNewOrder.setCustomerCode(data.get("CREDIT_NO_LOCK_CUSTOMER_CODE"));

        List<PartsOrderItem> items = createPartsNewOrder.getPosOrderItems();
        if (!items.isEmpty()) {
            PartsOrderItem item = items.get(0);
            item.setOrderDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
            item.setEtaDate(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
            item.setBtobCustomerId(data.get("CREDIT_NO_LOCK_CUSTOMER_BTOB_ID"));
            item.setCustomerCode(data.get("CREDIT_NO_LOCK_CUSTOMER_CODE"));

        }

        Response response = RestResource.post(Route.createPartsOrder, createPartsNewOrder);

        result.put("orderNo", response.path("RESPONSE_BODY.orderNum"));
        result.put("orderId", response.path("RESPONSE_BODY.id"));
        return result;
    }

    public Map<String, String> createCustomerWithCreditLock() throws IOException {

        Map<String, String> result = new HashMap<>();

        Customer customer = (Customer) dataProvider.getData(String.valueOf(Ordersquery.CREATE_CUSTOMER_CREDITLOCK));
        customer.setName("Autogen" + new Faker().number().randomNumber(5, true));
        customer.setMobileNumber(String.valueOf(new Faker().number().randomNumber(10, true)));
        customer.setPhoneNumber(String.valueOf(new Faker().number().randomNumber(10, true)));

        Map<String, String> customerData = new HashMap<>();

        Response response = RestResource.post(Route.createCustomer, customer);

        customerData.put("CREDIT_LOCK_CUSTOMER_BTOB_ID", response.path("RESPONSE_BODY.id"));
        customerData.put("CREDIT_LOCK_CUSTOMER_ID", response.path("RESPONSE_BODY.id"));
        customerData.put("CREDIT_LOCK_CUSTOMER_CODE", response.path("RESPONSE_BODY.customerCode"));
        customerData.put("CREDIT_LOCK_CUSTOMER_NAME_ID",
                response.path("RESPONSE_BODY.name") + " (" + response.path("RESPONSE_BODY.customerCode") + ")");
        customerData.put("CREDIT_LOCK_CUSTOMER_NAME", response.path("RESPONSE_BODY.name"));
        customerData.put("CREDIT_LOCK_CUSTOMER_NAME-ID",
                response.path("RESPONSE_BODY.name") + "-" + response.path("RESPONSE_BODY.customerCode"));

        return customerData;

    }

    public Map<String, String> createCustomerWithOutStandingAmountAndDays(String outStandingAmount,
            String outStandingDays) throws IOException {

        Map<String, String> result = new HashMap<>();

        Customer customer = (Customer) dataProvider.getData(String.valueOf(Ordersquery.CREATE_CUSTOMER_CREDITLOCK));
        customer.setName("AutogenCreditLock" + new Faker().number().randomNumber(5, true));
        customer.setMobileNumber(String.valueOf(new Faker().number().randomNumber(10, true)));
        customer.setPhoneNumber(String.valueOf(new Faker().number().randomNumber(10, true)));
        customer.setCreditOutstandingDays(outStandingDays);
        customer.setCreditOutstandingLimit(outStandingAmount);

        Map<String, String> customerData = new HashMap<>();

        Response response = RestResource.post(Route.createCustomer, customer);

        customerData.put("CREDIT_LOCK_CUSTOMER_BTOB_ID", response.path("RESPONSE_BODY.id"));
        customerData.put("CREDIT_LOCK_CUSTOMER_ID", response.path("RESPONSE_BODY.id"));
        customerData.put("CREDIT_LOCK_CUSTOMER_CODE", response.path("RESPONSE_BODY.customerCode"));
        customerData.put("CREDIT_LOCK_CUSTOMER_NAME_ID",
                response.path("RESPONSE_BODY.name") + " (" + response.path("RESPONSE_BODY.customerCode") + ")");
        customerData.put("CREDIT_LOCK_CUSTOMER_NAME", response.path("RESPONSE_BODY.name"));
        customerData.put("CREDIT_LOCK_CUSTOMER_NAME-ID",
                response.path("RESPONSE_BODY.name") + "-" + response.path("RESPONSE_BODY.customerCode"));

        return customerData;

    }

    public Map<String, String> createPartsOrder_For_OutStandingData(Map<String, String> data) {

        Map<String, String> result = new HashMap<>();

        createPartsNewOrder = (CreatePartsNewOrder) dataProvider
                .getData(String.valueOf(Ordersquery.CREATE_PARTS_ORDER));

        createPartsNewOrder.setOrderDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
        createPartsNewOrder.setEtaDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
        createPartsNewOrder
                .setOrderEnqConfirmedDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
        createPartsNewOrder.setCustomerName(data.get("CREDIT_LOCK_CUSTOMER_NAME"));
        createPartsNewOrder.setBtobCustomerId(data.get("CREDIT_LOCK_CUSTOMER_BTOB_ID"));
        createPartsNewOrder.setCustomerId(data.get("CREDIT_LOCK_CUSTOMER_BTOB_ID"));
        List<PartsOrderItem> items = createPartsNewOrder.getPosOrderItems();
        createPartsNewOrder.setCustomerCode(data.get("CREDIT_LOCK_CUSTOMER_CODE"));
        if (!items.isEmpty()) {
            PartsOrderItem item = items.get(0);
            item.setOrderDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
            item.setEtaDate(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
            item.setBtobCustomerId(data.get("CREDIT_LOCK_CUSTOMER_BTOB_ID"));
            item.setCustomerCode(data.get("CREDIT_LOCK_CUSTOMER_CODE"));
        }

        Response response = RestResource.post(Route.createPartsOrder, createPartsNewOrder);

        result.put("orderNo", response.path("RESPONSE_BODY.orderNum"));
        result.put("orderId", response.path("RESPONSE_BODY.id"));
        result.put("customerid", response.path("RESPONSE_BODY.customerId"));
        result.put("statuscode", String.valueOf(response.statusCode()));
        System.out.println(result.put("orderNo", response.path("RESPONSE_BODY.orderNum")));
        return result;

    }

    public Map<String, String> createCustomerWithCreditLock_Igst() throws IOException {

        Map<String, String> result = new HashMap<>();

        Customer customer = (Customer) dataProvider.getData(String.valueOf(Ordersquery.IGST_CREDIT_LOCK_CUSTOMER));
        customer.setName("Autogen" + new Faker().number().randomNumber(8, true));
//        Address address = new Address();
//        address.setPhoneNumber(String.valueOf(new Faker().number().randomNumber(10,true)));
//        customer.setAddress(address);
        customer.setMobileNumber(String.valueOf(new Faker().number().randomNumber(10, true)));
        customer.setPhoneNumber(String.valueOf(new Faker().number().randomNumber(10, true)));

        Map<String, String> customerData = new HashMap<>();

        Response response = RestResource.post(Route.createCustomer, customer);

        customerData.put("CREDIT_LOCK_CUSTOMER_BTOB_ID", response.path("RESPONSE_BODY.id"));
        customerData.put("CREDIT_LOCK_CUSTOMER_ID", response.path("RESPONSE_BODY.id"));
        customerData.put("CREDIT_LOCK_CUSTOMER_CODE", response.path("RESPONSE_BODY.customerCode"));
        customerData.put("CREDIT_LOCK_CUSTOMER_NAME_ID",
                response.path("RESPONSE_BODY.name") + " (" + response.path("RESPONSE_BODY.customerCode") + ")");
        customerData.put("CREDIT_LOCK_CUSTOMER_NAME", response.path("RESPONSE_BODY.name"));
        customerData.put("CREDIT_LOCK_CUSTOMER_NAME-ID",
                response.path("RESPONSE_BODY.name") + "-" + response.path("RESPONSE_BODY.customerCode"));
        // dataMap.put("CREDIT_LOCK_CUSTOMER", customerData);
        // dataProvider.updateCustomerData(customerData);
        return customerData;

    }

    public Map<String, String> createCustomerNoCreditLock() throws IOException {

        Map<String, String> result = new HashMap<>();

        Customer customer = (Customer) dataProvider.getData(String.valueOf(Ordersquery.CREATE_CUSTOMER_NO_CREDITLOCK));
        customer.setName("Autogen" + new Faker().number().randomNumber(8, true));
        // Address address = new Address();
        // address.setPhoneNumber(String.valueOf(new
        // Faker().number().randomNumber(10,true)));
        // customer.setAddress(address);
        customer.setMobileNumber(String.valueOf(new Faker().number().randomNumber(10, true)));
        customer.setPhoneNumber(String.valueOf(new Faker().number().randomNumber(10, true)));

        Map<String, String> customerData = new HashMap<>();

        Response response = RestResource.post(Route.createCustomer, customer);

        customerData.put("CREDIT_NO_LOCK_CUSTOMER_BTOB_ID", response.path("RESPONSE_BODY.id"));
        customerData.put("CREDIT_NO_LOCK_CUSTOMER_ID", response.path("RESPONSE_BODY.id"));
        customerData.put("CREDIT_NO_LOCK_CUSTOMER_CODE", response.path("RESPONSE_BODY.customerCode"));
        customerData.put("CREDIT_NO_LOCK_CUSTOMER_NAME_ID",
                response.path("RESPONSE_BODY.name") + " (" + response.path("RESPONSE_BODY.customerCode") + ")");
        customerData.put("CREDIT_NO_LOCK_CUSTOMER_NAME", response.path("RESPONSE_BODY.name"));
        customerData.put("CREDIT_NO_LOCK_CUSTOMER_NAME-ID",
                response.path("RESPONSE_BODY.name") + "-" + response.path("RESPONSE_BODY.customerCode"));
        // dataMap.put("CREDIT_NO_LOCK_CUSTOMER", customerData);
        // dataProvider.updateCustomerData(customerData);
        return customerData;

    }

    public Map<String, String> createCustomerKooversBranch_IGST(CreditLockData creditLockData) throws IOException {

        Map<String, String> result = new HashMap<>();

        Customer customer = (Customer) dataProvider
                .getData(String.valueOf(Ordersquery.IGST_KOOVERS_BRANCH_NO_CREDIT_LOCK_CUSTOMER));
        customer.setName("Autogen" + new Faker().number().randomNumber(8, true));
        // Address address = new Address();
        // address.setPhoneNumber(String.valueOf(new
        // Faker().number().randomNumber(10,true)));
        // customer.setAddress(address);
        customer.setMobileNumber(String.valueOf(new Faker().number().randomNumber(10, true)));
        customer.setPhoneNumber(String.valueOf(new Faker().number().randomNumber(10, true)));
        if (creditLockData.equals(CreditLockData.WITHOUT_CREDIT_LOCK)) {
            customer.setCashOutstandingLimit("100000000");
            customer.setCreditOutstandingLimit("100000000");
            customer.setCashOutstandingDays("20");
            customer.setCreditOutstandingDays("20");
        }

        Map<String, String> customerData = new HashMap<>();

        Response response = RestResource.post(Route.createCustomer, customer);
        if (creditLockData.equals(CreditLockData.WITHOUT_CREDIT_LOCK)) {
            customerData.put("CREDIT_NO_LOCK_CUSTOMER_BTOB_ID", response.path("RESPONSE_BODY.id"));
            customerData.put("CREDIT_NO_LOCK_CUSTOMER_ID", response.path("RESPONSE_BODY.id"));
            customerData.put("CREDIT_NO_LOCK_CUSTOMER_CODE", response.path("RESPONSE_BODY.customerCode"));
            customerData.put("CREDIT_NO_LOCK_CUSTOMER_NAME_ID",
                    response.path("RESPONSE_BODY.name") + " (" + response.path("RESPONSE_BODY.customerCode") + ")");
            customerData.put("CREDIT_NO_LOCK_CUSTOMER_NAME", response.path("RESPONSE_BODY.name"));
            customerData.put("CREDIT_NO_LOCK_CUSTOMER_NAME-ID",
                    response.path("RESPONSE_BODY.name") + "-" + response.path("RESPONSE_BODY.customerCode"));
        }
        if (creditLockData.equals(CreditLockData.WITH_CREDIT_LOCK)) {
            customerData.put("CREDIT_LOCK_CUSTOMER_BTOB_ID", response.path("RESPONSE_BODY.id"));
            customerData.put("CREDIT_LOCK_CUSTOMER_ID", response.path("RESPONSE_BODY.id"));
            customerData.put("CREDIT_LOCK_CUSTOMER_CODE", response.path("RESPONSE_BODY.customerCode"));
            customerData.put("CREDIT_LOCK_CUSTOMER_NAME_ID",
                    response.path("RESPONSE_BODY.name") + " (" + response.path("RESPONSE_BODY.customerCode") + ")");
            customerData.put("CREDIT_LOCK_CUSTOMER_NAME", response.path("RESPONSE_BODY.name"));
            customerData.put("CREDIT_LOCK_CUSTOMER_NAME-ID",
                    response.path("RESPONSE_BODY.name") + "-" + response.path("RESPONSE_BODY.customerCode"));
        }
        // dataMap.put("CREDIT_NO_LOCK_CUSTOMER", customerData);
        // dataProvider.updateCustomerData(customerData);
        return customerData;

    }

    public String addCustomerPriceList(Map<String, String> customerData, CreditLockData customerType, String brand) {
        AddCustomerPriceList[] priceListData;

        Map<String, String> result = new HashMap<>();

        priceListData = (AddCustomerPriceList[]) dataProvider
                .getData(String.valueOf(Ordersquery.ADD_CUSTOMER_PRICE_LIST));

        if (customerType.equals(CreditLockData.WITH_CREDIT_LOCK)) {
            if (brand.equalsIgnoreCase("MAHINDRA")) {
                for (AddCustomerPriceList addPriceList : priceListData) {
                    addPriceList.setPrdBrand("MAHINDRA");
                    addPriceList.setCustomerId(customerData.get("CREDIT_LOCK_CUSTOMER_ID"));
                    addPriceList.setCustomerCode(customerData.get("CREDIT_LOCK_CUSTOMER_CODE"));
                    addPriceList.setCustomerName(customerData.get("CREDIT_LOCK_CUSTOMER_NAME"));
                    addPriceList.setPriceListName(customerData.get("CREDIT_LOCK_CUSTOMER_NAME"));
                }
            } else if (brand.equalsIgnoreCase("TOYOTA")) {
                for (AddCustomerPriceList addPriceList : priceListData) {
                    addPriceList.setPrdBrand("TOYOTA");
                    addPriceList.setCustomerId(customerData.get("CREDIT_LOCK_CUSTOMER_ID"));
                    addPriceList.setCustomerCode(customerData.get("CREDIT_LOCK_CUSTOMER_CODE"));
                    addPriceList.setCustomerName(customerData.get("CREDIT_LOCK_CUSTOMER_NAME"));
                    addPriceList.setPriceListName(customerData.get("CREDIT_LOCK_CUSTOMER_NAME"));
                }
            }

        }

        if (customerType.equals(CreditLockData.WITHOUT_CREDIT_LOCK)) {
            if (brand.equalsIgnoreCase("MAHINDRA")) {
                for (AddCustomerPriceList addPriceList : priceListData) {
                    addPriceList.setPrdBrand("MAHINDRA");
                    addPriceList.setCustomerId(customerData.get("CREDIT_NO_LOCK_CUSTOMER_ID"));
                    addPriceList.setCustomerCode(customerData.get("CREDIT_NO_LOCK_CUSTOMER_CODE"));
                    addPriceList.setCustomerName(customerData.get("CREDIT_NO_LOCK_CUSTOMER_NAME"));
                    addPriceList.setPriceListName(customerData.get("CREDIT_NO_LOCK_CUSTOMER_NAME"));
                }
            }

        }

        Response response = RestResource.post(Route.customerPriceListTOD, priceListData);

        return String.valueOf(response.statusCode());

    }

    public enum CreditLockData {
        WITH_CREDIT_LOCK, WITHOUT_CREDIT_LOCK;
    }

    public Map<String, String> createCustomerKooversBranch_CGST(CreditLockData creditLockData, boolean tcsAvailable)
            throws IOException {

        Map<String, String> result = new HashMap<>();

        Customer customer = (Customer) dataProvider
                .getData(String.valueOf(Ordersquery.CGST_KOOVERS_BRANCH_NO_CREDIT_LOCK_CUSTOMER));
        customer.setName("Autogen" + new Faker().number().randomNumber(8, true));
        // Address address = new Address();
        // address.setPhoneNumber(String.valueOf(new
        // Faker().number().randomNumber(10,true)));
        // customer.setAddress(address);
        customer.setMobileNumber(String.valueOf(new Faker().number().randomNumber(10, true)));
        customer.setPhoneNumber(String.valueOf(new Faker().number().randomNumber(10, true)));
        if (tcsAvailable) {
            customer.setIsTcsDeduct("Y");
        }
        if (creditLockData.equals(CreditLockData.WITHOUT_CREDIT_LOCK)) {
            customer.setCashOutstandingLimit("100000000");
            customer.setCreditOutstandingLimit("100000000");
            customer.setCashOutstandingDays("20");
            customer.setCreditOutstandingDays("20");
        }

        Map<String, String> customerData = new HashMap<>();

        Response response = RestResource.post(Route.createCustomer, customer);

        customerData.put("CREDIT_NO_LOCK_CUSTOMER_BTOB_ID", response.path("RESPONSE_BODY.id"));
        customerData.put("CREDIT_NO_LOCK_CUSTOMER_ID", response.path("RESPONSE_BODY.id"));
        customerData.put("CREDIT_NO_LOCK_CUSTOMER_CODE", response.path("RESPONSE_BODY.customerCode"));
        customerData.put("CREDIT_NO_LOCK_CUSTOMER_NAME_ID",
                response.path("RESPONSE_BODY.name") + " (" + response.path("RESPONSE_BODY.customerCode") + ")");
        customerData.put("CREDIT_NO_LOCK_CUSTOMER_NAME", response.path("RESPONSE_BODY.name"));
        customerData.put("CREDIT_NO_LOCK_CUSTOMER_NAME-ID",
                response.path("RESPONSE_BODY.name") + "-" + response.path("RESPONSE_BODY.customerCode"));
        if (creditLockData.equals(CreditLockData.WITH_CREDIT_LOCK)) {
            customerData.put("CREDIT_LOCK_CUSTOMER_BTOB_ID", response.path("RESPONSE_BODY.id"));
            customerData.put("CREDIT_LOCK_CUSTOMER_ID", response.path("RESPONSE_BODY.id"));
            customerData.put("CREDIT_LOCK_CUSTOMER_CODE", response.path("RESPONSE_BODY.customerCode"));
            customerData.put("CREDIT_LOCK_CUSTOMER_NAME_ID",
                    response.path("RESPONSE_BODY.name") + " (" + response.path("RESPONSE_BODY.customerCode") + ")");
            customerData.put("CREDIT_LOCK_CUSTOMER_NAME", response.path("RESPONSE_BODY.name"));
            customerData.put("CREDIT_LOCK_CUSTOMER_NAME-ID",
                    response.path("RESPONSE_BODY.name") + "-" + response.path("RESPONSE_BODY.customerCode"));
        }

        // dataMap.put("CREDIT_NO_LOCK_CUSTOMER", customerData);
        // dataProvider.updateCustomerData(customerData);
        return customerData;

    }

    public Map<String, String> createCustomerNoCreditLock_IGST() throws IOException {

        Map<String, String> result = new HashMap<>();

        Customer customer = (Customer) dataProvider.getData(String.valueOf(Ordersquery.IGST_NO_CREDIT_LOCK_CUSTOMER));
        customer.setName("Autogen" + new Faker().number().randomNumber(8, true));
        // Address address = new Address();
        // address.setPhoneNumber(String.valueOf(new
        // Faker().number().randomNumber(10,true)));
        // customer.setAddress(address);
        customer.setMobileNumber(String.valueOf(new Faker().number().randomNumber(10, true)));
        customer.setPhoneNumber(String.valueOf(new Faker().number().randomNumber(10, true)));

        Map<String, String> customerData = new HashMap<>();

        Response response = RestResource.post(Route.createCustomer, customer);

        customerData.put("CREDIT_NO_LOCK_CUSTOMER_BTOB_ID", response.path("RESPONSE_BODY.id"));
        customerData.put("CREDIT_NO_LOCK_CUSTOMER_ID", response.path("RESPONSE_BODY.id"));
        customerData.put("CREDIT_NO_LOCK_CUSTOMER_CODE", response.path("RESPONSE_BODY.customerCode"));
        customerData.put("CREDIT_NO_LOCK_CUSTOMER_NAME_ID",
                response.path("RESPONSE_BODY.name") + " (" + response.path("RESPONSE_BODY.customerCode") + ")");
        customerData.put("CREDIT_NO_LOCK_CUSTOMER_NAME", response.path("RESPONSE_BODY.name"));
        customerData.put("CREDIT_NO_LOCK_CUSTOMER_NAME-ID",
                response.path("RESPONSE_BODY.name") + "-" + response.path("RESPONSE_BODY.customerCode"));
        // dataMap.put("CREDIT_NO_LOCK_CUSTOMER", customerData);
        // dataProvider.updateCustomerData(customerData);
        return customerData;

    }

    public Map<String, String> createCustomerKooversBranchWithCreditLock_IGST() throws IOException {

        Map<String, String> result = new HashMap<>();

        Customer customer = (Customer) dataProvider.getData(String.valueOf(Ordersquery.IGST_NO_CREDIT_LOCK_CUSTOMER));
        customer.setName("Autogen" + new Faker().number().randomNumber(8, true));
        // Address address = new Address();
        // address.setPhoneNumber(String.valueOf(new
        // Faker().number().randomNumber(10,true)));
        // customer.setAddress(address);
        customer.setMobileNumber(String.valueOf(new Faker().number().randomNumber(10, true)));
        customer.setPhoneNumber(String.valueOf(new Faker().number().randomNumber(10, true)));

        Map<String, String> customerData = new HashMap<>();

        Response response = RestResource.post(Route.createCustomer, customer);

        customerData.put("CREDIT_NO_LOCK_CUSTOMER_BTOB_ID", response.path("RESPONSE_BODY.id"));
        customerData.put("CREDIT_NO_LOCK_CUSTOMER_ID", response.path("RESPONSE_BODY.id"));
        customerData.put("CREDIT_NO_LOCK_CUSTOMER_CODE", response.path("RESPONSE_BODY.customerCode"));
        customerData.put("CREDIT_NO_LOCK_CUSTOMER_NAME_ID",
                response.path("RESPONSE_BODY.name") + " (" + response.path("RESPONSE_BODY.customerCode") + ")");
        customerData.put("CREDIT_NO_LOCK_CUSTOMER_NAME", response.path("RESPONSE_BODY.name"));
        customerData.put("CREDIT_NO_LOCK_CUSTOMER_NAME-ID",
                response.path("RESPONSE_BODY.name") + "-" + response.path("RESPONSE_BODY.customerCode"));
        // dataMap.put("CREDIT_NO_LOCK_CUSTOMER", customerData);
        // dataProvider.updateCustomerData(customerData);
        return customerData;

    }

    public Map<String, String> createCustomerCreditLock_IGST() throws IOException {

        Map<String, String> result = new HashMap<>();

        Customer customer = (Customer) dataProvider.getData(String.valueOf(Ordersquery.IGST_CREDIT_LOCK_CUSTOMER));
        customer.setName("Autogen" + new Faker().number().randomNumber(8, true));
        // Address address = new Address();
        // address.setPhoneNumber(String.valueOf(new
        // Faker().number().randomNumber(10,true)));
        // customer.setAddress(address);
        customer.setMobileNumber(String.valueOf(new Faker().number().randomNumber(10, true)));
        customer.setPhoneNumber(String.valueOf(new Faker().number().randomNumber(10, true)));

        Map<String, String> customerData = new HashMap<>();

        Response response = RestResource.post(Route.createCustomer, customer);

        customerData.put("CREDIT_NO_LOCK_CUSTOMER_BTOB_ID", response.path("RESPONSE_BODY.id"));
        customerData.put("CREDIT_NO_LOCK_CUSTOMER_ID", response.path("RESPONSE_BODY.id"));
        customerData.put("CREDIT_NO_LOCK_CUSTOMER_CODE", response.path("RESPONSE_BODY.customerCode"));
        customerData.put("CREDIT_NO_LOCK_CUSTOMER_NAME_ID",
                response.path("RESPONSE_BODY.name") + " (" + response.path("RESPONSE_BODY.customerCode") + ")");
        customerData.put("CREDIT_NO_LOCK_CUSTOMER_NAME", response.path("RESPONSE_BODY.name"));
        customerData.put("CREDIT_NO_LOCK_CUSTOMER_NAME-ID",
                response.path("RESPONSE_BODY.name") + "-" + response.path("RESPONSE_BODY.customerCode"));
        // dataMap.put("CREDIT_NO_LOCK_CUSTOMER", customerData);
        // dataProvider.updateCustomerData(customerData);
        return customerData;

    }

    public String getStockQty(String partCode) {
        int myInt;
        try {

            Map<String, String> result = new HashMap<>();

            Response response = RestResource.get(String.format(Route.availableQty, partCode));

            float resultQty = response.path("RESPONSE_BODY[0].matAvailableQty");

            myInt = (int) resultQty;
        } catch (Exception e) {
            return "-1";
        }
        return Integer.toString(myInt);
    }

    public Map<String, String> createPartsOrder() {

        Map<String, String> result = new HashMap<>();

        createPartsNewOrder = (CreatePartsNewOrder) dataProvider
                .getData(String.valueOf(Ordersquery.CREATE_PARTS_ORDER));

        createPartsNewOrder.setOrderDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
        createPartsNewOrder.setEtaDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
        createPartsNewOrder
                .setOrderEnqConfirmedDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
        createPartsNewOrder.setCustomerName(dataProvider.getJsonData("CREDIT_LOCK_CUSTOMER_NAME"));
        createPartsNewOrder.setBtobCustomerId(dataProvider.getJsonData("CREDIT_LOCK_CUSTOMER_BTOB_ID"));
        createPartsNewOrder.setCustomerId(dataProvider.getJsonData("CREDIT_LOCK_CUSTOMER_BTOB_ID"));
        List<PartsOrderItem> items = createPartsNewOrder.getPosOrderItems();
        createPartsNewOrder.setCustomerCode(dataProvider.getJsonData("CREDIT_LOCK_CUSTOMER_CODE"));
        if (!items.isEmpty()) {
            PartsOrderItem item = items.get(0);
            item.setOrderDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
            item.setEtaDate(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
            item.setBtobCustomerId(dataProvider.getJsonData("CREDIT_LOCK_CUSTOMER_BTOB_ID"));
            item.setCustomerCode(dataProvider.getJsonData("CREDIT_LOCK_CUSTOMER_CODE"));
        }

        Response response = RestResource.post(Route.createPartsOrder, createPartsNewOrder);

        result.put("orderNo", response.path("RESPONSE_BODY.orderNum"));
        result.put("orderId", response.path("RESPONSE_BODY.id"));
        result.put("customerid", response.path("RESPONSE_BODY.customerId"));
        result.put("statuscode", String.valueOf(response.statusCode()));
        System.out.println(result.put("orderNo", response.path("RESPONSE_BODY.orderNum")));
        return result;

    }

    public Map<String, String> createPartsOrder_IGST(Map<String, String> data1) {

        Map<String, String> result = new HashMap<>();

        createPartsNewOrder = (CreatePartsNewOrder) dataProvider
                .getData(String.valueOf(Ordersquery.CREATE_PARTS_ORDER));

        createPartsNewOrder.setOrderDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
        createPartsNewOrder.setEtaDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
        createPartsNewOrder
                .setOrderEnqConfirmedDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
        createPartsNewOrder.setCustomerName(data1.get("CREDIT_LOCK_CUSTOMER_NAME"));
        createPartsNewOrder.setBtobCustomerId(data1.get("CREDIT_LOCK_CUSTOMER_BTOB_ID"));
        createPartsNewOrder.setCustomerId(data1.get("CREDIT_LOCK_CUSTOMER_BTOB_ID"));
        List<PartsOrderItem> items = createPartsNewOrder.getPosOrderItems();
        createPartsNewOrder.setCustomerCode(data1.get("CREDIT_LOCK_CUSTOMER_CODE"));
        if (!items.isEmpty()) {
            PartsOrderItem item = items.get(0);
            item.setOrderDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
            item.setEtaDate(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
            item.setBtobCustomerId(data1.get("CREDIT_LOCK_CUSTOMER_BTOB_ID"));
            item.setCustomerCode(data1.get("CREDIT_LOCK_CUSTOMER_CODE"));
        }

        Response response = RestResource.post(Route.createPartsOrder, createPartsNewOrder);

        result.put("orderNo", response.path("RESPONSE_BODY.orderNum"));
        result.put("orderId", response.path("RESPONSE_BODY.id"));
        result.put("customerid", response.path("RESPONSE_BODY.customerId"));
        result.put("statuscode", String.valueOf(response.statusCode()));
        System.out.println(result.put("orderNo", response.path("RESPONSE_BODY.orderNum")));
        return result;

    }

    public Map<String, String> createNoCreditLockPartsOrder() {

        Map<String, String> result = new HashMap<>();

        createPartsNewOrder = (CreatePartsNewOrder) dataProvider
                .getData(String.valueOf(Ordersquery.CREATE_NO_CREDIT_LOCK_ORDER));

        createPartsNewOrder.setOrderDt(new RestResource().dbDateFormatter(LocalDate.now().toString()) + " "
                + new RestResource().currentLocalTime());
        createPartsNewOrder.setEtaDt(new RestResource().dbDateFormatter(LocalDate.now().toString()) + " "
                + new RestResource().currentLocalTime());
        createPartsNewOrder.setOrderEnqConfirmedDt(new RestResource().dbDateFormatter(LocalDate.now().toString()) + " "
                + new RestResource().currentLocalTime());
        createPartsNewOrder.setCustomerName(dataProvider.getJsonData("CREDIT_NO_LOCK_CUSTOMER_NAME"));
        createPartsNewOrder.setBtobCustomerId(dataProvider.getJsonData("CREDIT_NO_LOCK_CUSTOMER_BTOB_ID"));
        createPartsNewOrder.setCustomerId(dataProvider.getJsonData("CREDIT_NO_LOCK_CUSTOMER_BTOB_ID"));
        createPartsNewOrder.setCustomerCode(dataProvider.getJsonData("CREDIT_NO_LOCK_CUSTOMER_CODE"));

        List<PartsOrderItem> items = createPartsNewOrder.getPosOrderItems();
        if (!items.isEmpty()) {
            PartsOrderItem item = items.get(0);
            item.setOrderDt(new RestResource().dbDateFormatter(LocalDate.now().toString()) + " "
                    + new RestResource().currentLocalTime());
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

    public Map<String, String> createNoCreditLock_BS6_EnginOil_PartsOrder(Map<String, String> data1) {

        Map<String, String> result = new HashMap<>();

        createPartsNewOrder = (CreatePartsNewOrder) dataProvider
                .getData(String.valueOf(Ordersquery.CREATE_PARTS_ORDER_BS6_ENGIN_OIL));

        createPartsNewOrder.setOrderDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
        createPartsNewOrder.setEtaDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
        createPartsNewOrder
                .setOrderEnqConfirmedDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
        createPartsNewOrder.setCustomerName(data1.get("CREDIT_NO_LOCK_CUSTOMER_NAME"));
        createPartsNewOrder.setBtobCustomerId(data1.get("CREDIT_NO_LOCK_CUSTOMER_BTOB_ID"));
        createPartsNewOrder.setCustomerId(data1.get("CREDIT_NO_LOCK_CUSTOMER_BTOB_ID"));
        createPartsNewOrder.setCustomerCode(data1.get("CREDIT_NO_LOCK_CUSTOMER_CODE"));

        List<PartsOrderItem> items = createPartsNewOrder.getPosOrderItems();
        if (!items.isEmpty()) {
            PartsOrderItem item = items.get(0);
            item.setOrderDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
            item.setEtaDate(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
            item.setBtobCustomerId(data1.get("CREDIT_NO_LOCK_CUSTOMER_BTOB_ID"));
            item.setCustomerCode(data1.get("CREDIT_NO_LOCK_CUSTOMER_CODE"));
        }

        Response response = RestResource.post(Route.createPartsOrder, createPartsNewOrder);

        result.put("orderNo", response.path("RESPONSE_BODY.orderNum"));
        result.put("orderId", response.path("RESPONSE_BODY.id"));
        result.put("customerid", response.path("RESPONSE_BODY.customerId"));
        result.put("statuscode", String.valueOf(response.statusCode()));
        System.out.println(result.put("orderNo", response.path("RESPONSE_BODY.orderNum")));
        return result;

    }

    public Map<String, String> createNoCreditLockPartsOrder_Igst(Map<String, String> data) {
        Map<String, String> data1 = RestResource.getCookieAndToken();
        Map<String, String> result = new HashMap<>();
        HashMap<String, String> headers = new HashMap<>();
        headers.put("authorization", data1.get("Token"));
        headers.put("Cookie", data1.get("Cookie"));
        headers.put("user-agent", "DTzzsSBD+sWVWz6/GUXmD/w283Q68LqYgt4dANUCJIfDcK+7YkI5m5HbgWyWjUuc");
        headers.put("Host", "192.168.1.136:8080");
        headers.put("content-type", "application/json");
        headers.put("referer", "http://192.168.1.136");

        createPartsNewOrder = (CreatePartsNewOrder) dataProvider
                .getData(String.valueOf(Ordersquery.CREATE_NO_CREDIT_LOCK_ORDER));

        createPartsNewOrder.setOrderDt(new RestResource().dbDateFormatter(LocalDate.now().toString()) + " "
                + new RestResource().currentLocalTime());
        createPartsNewOrder.setEtaDt(new RestResource().dbDateFormatter(LocalDate.now().toString()) + " "
                + new RestResource().currentLocalTime());
        createPartsNewOrder.setOrderEnqConfirmedDt(new RestResource().dbDateFormatter(LocalDate.now().toString()) + " "
                + new RestResource().currentLocalTime());
        createPartsNewOrder.setCustomerName(data.get("CREDIT_NO_LOCK_CUSTOMER_NAME"));
        createPartsNewOrder.setBtobCustomerId(data.get("CREDIT_NO_LOCK_CUSTOMER_BTOB_ID"));
        createPartsNewOrder.setCustomerId(data.get("CREDIT_NO_LOCK_CUSTOMER_BTOB_ID"));
        createPartsNewOrder.setCustomerCode(data.get("CREDIT_NO_LOCK_CUSTOMER_CODE"));

        List<PartsOrderItem> items = createPartsNewOrder.getPosOrderItems();
        if (!items.isEmpty()) {
            PartsOrderItem item = items.get(0);
            item.setOrderDt(new RestResource().dbDateFormatter(LocalDate.now().toString()) + " "
                    + new RestResource().currentLocalTime());
            item.setBtobCustomerId(data.get("CREDIT_NO_LOCK_CUSTOMER_BTOB_ID"));
            item.setCustomerCode(data.get("CREDIT_NO_LOCK_CUSTOMER_CODE"));
        }

        Response response = RestResource.post(Route.createPartsOrder, createPartsNewOrder);

        result.put("orderNo", response.path("RESPONSE_BODY.orderNum"));
        result.put("orderId", response.path("RESPONSE_BODY.id"));
        result.put("customerid", response.path("RESPONSE_BODY.customerId"));
        result.put("statuscode", String.valueOf(response.statusCode()));
        System.out.println(result.put("orderNo", response.path("RESPONSE_BODY.orderNum")));
        return result;

    }

    public Response addInventory() {

        Map<String, String> result = new HashMap<>();

        addInventory = (AddInventory[]) dataProvider.getData(String.valueOf(Ordersquery.ADD_INVENTORY));
        for (AddInventory newaddInventory : addInventory) {
            newaddInventory.setBatchGoodsReceivedDate(restResource.dbDateFormatter(LocalDate.now().toString()));
            newaddInventory.setVdrInvoiceDt(restResource.dbDateFormatter(LocalDate.now().toString()));
        }

        Response response = RestResource.post(Route.addInventory, addInventory);
        return response;

    }

    public Response addInsuranceOrderInventory() {

        Map<String, String> result = new HashMap<>();

        AddInventory[] addInventory = (AddInventory[]) dataProvider
                .getData(String.valueOf(Ordersquery.INSURANCE_ORDER_INVENTORY));
        for (AddInventory newaddInventory : addInventory) {
            newaddInventory.setBatchGoodsReceivedDate(restResource.dbDateFormatter(LocalDate.now().toString()));
            newaddInventory.setVdrInvoiceDt(restResource.dbDateFormatter(LocalDate.now().toString()));
        }

        Response response = RestResource.post(Route.addInventory, addInventory);
        return response;

    }

    public Response addIGST_Inventory() {

        Map<String, String> result = new HashMap<>();

        addIGSTInventories = (AddIGST_Inventory[]) dataProvider.getData(String.valueOf(Ordersquery.ADD_IGST_INVENTORY));
        for (AddIGST_Inventory addIGSTInventorie : addIGSTInventories) {
            addIGSTInventorie.setBatchGoodsReceivedDate(restResource.dbDateFormatter(LocalDate.now().toString()));
            addIGSTInventorie.setVdrInvoiceDt(restResource.dbDateFormatter(LocalDate.now().toString()));
        }

        Response response = RestResource.post(Route.addIgstInventory, addIGSTInventories);
        return response;
    }

    public Response addGearOil_Inventory() {

        Map<String, String> result = new HashMap<>();

        addIGSTInventories = (AddIGST_Inventory[]) dataProvider
                .getData(String.valueOf(Ordersquery.ADD_GEAR_OIL_IGST_INVENTORY));
        for (AddIGST_Inventory addIGSTInventorie : addIGSTInventories) {
            addIGSTInventorie.setBatchGoodsReceivedDate(restResource.dbDateFormatter(LocalDate.now().toString()));
            addIGSTInventorie.setVdrInvoiceDt(restResource.dbDateFormatter(LocalDate.now().toString()));
        }

        Response response = RestResource.post(Route.addIgstInventory, addIGSTInventories);
        return response;
    }

    public Response addBS6_EnginOil_Inventory() {

        Map<String, String> result = new HashMap<>();

        addIGSTInventories = (AddIGST_Inventory[]) dataProvider.getData(String.valueOf(Ordersquery.ADD_BS6_ENGINOIL));
        for (AddIGST_Inventory addIGSTInventorie : addIGSTInventories) {
            addIGSTInventorie.setBatchGoodsReceivedDate(LocalDate.now().toString());
            addIGSTInventorie.setVdrInvoiceDt(LocalDate.now().toString());
        }

        Response response = RestResource.post(Route.addIgstInventory, addIGSTInventories);
        return response;
    }

    public Response add_Swich_Inventory_MarginLock_IGST() {

        Map<String, String> result = new HashMap<>();

        addIGSTInventories = (AddIGST_Inventory[]) dataProvider
                .getData(String.valueOf(Ordersquery.ADD_SWITCH_MARGINLOCK_IGST));
        for (AddIGST_Inventory addIGSTInventorie : addIGSTInventories) {
            addIGSTInventorie.setBatchGoodsReceivedDate(LocalDate.now().toString());
            addIGSTInventorie.setVdrInvoiceDt(LocalDate.now().toString());
        }

        Response response = RestResource.post(Route.addIgstInventory, addIGSTInventories);
        return response;
    }

    public Response add_Swich_Inventory_MarginLock_CGST() {

        Map<String, String> result = new HashMap<>();

        addIGSTInventories = (AddIGST_Inventory[]) dataProvider
                .getData(String.valueOf(Ordersquery.ADD_SWITCH_MARGINLOCK_CGST));
        for (AddIGST_Inventory addIGSTInventorie : addIGSTInventories) {
            addIGSTInventorie.setBatchGoodsReceivedDate(LocalDate.now().toString());
            addIGSTInventorie.setVdrInvoiceDt(LocalDate.now().toString());
        }

        Response response = RestResource.post(Route.addIgstInventory, addIGSTInventories);
        return response;
    }

    public Map<String, String> createGearOilPartsOrder() {

        Map<String, String> result = new HashMap<>();

        createPartsNewOrder = (CreatePartsNewOrder) dataProvider
                .getData(String.valueOf(Ordersquery.CREATE_GEAR_OIL_IGST_INVENTORY));

        createPartsNewOrder.setOrderDt(new RestResource().dbDateFormatter(LocalDate.now().toString()) + " "
                + new RestResource().currentLocalTime());
        createPartsNewOrder.setEtaDt(new RestResource().dbDateFormatter(LocalDate.now().toString()) + " "
                + new RestResource().currentLocalTime());
        createPartsNewOrder.setOrderEnqConfirmedDt(new RestResource().dbDateFormatter(LocalDate.now().toString()) + " "
                + new RestResource().currentLocalTime());
        createPartsNewOrder.setCustomerName(dataProvider.getJsonData("CREDIT_LOCK_CUSTOMER_NAME"));
        createPartsNewOrder.setBtobCustomerId(dataProvider.getJsonData("CREDIT_LOCK_CUSTOMER_BTOB_ID"));
        createPartsNewOrder.setCustomerId(dataProvider.getJsonData("CREDIT_LOCK_CUSTOMER_BTOB_ID"));
        createPartsNewOrder.setCustomerCode(dataProvider.getJsonData("CREDIT_LOCK_CUSTOMER_CODE"));

        List<PartsOrderItem> items = createPartsNewOrder.getPosOrderItems();
        if (!items.isEmpty()) {
            PartsOrderItem item = items.get(0);
            item.setOrderDt(new RestResource().dbDateFormatter(LocalDate.now().toString()) + " "
                    + new RestResource().currentLocalTime());
            item.setBtobCustomerId(dataProvider.getJsonData("CREDIT_LOCK_CUSTOMER_BTOB_ID"));
            item.setCustomerCode(dataProvider.getJsonData("CREDIT_LOCK_CUSTOMER_CODE"));
        }

        Response response = RestResource.post(Route.createPartsOrder, createPartsNewOrder);

        result.put("orderNo", response.path("RESPONSE_BODY.orderNum"));
        result.put("orderId", response.path("RESPONSE_BODY.id"));
        result.put("customerid", response.path("RESPONSE_BODY.customerId"));
        result.put("statuscode", String.valueOf(response.statusCode()));
        System.out.println(result.put("orderNo", response.path("RESPONSE_BODY.orderNum")));
        return result;

    }

    public Map<String, String> holdIgstInvoice(String orderId, String ordernumber) {

        Map<String, String> result = new HashMap<>();

        invoice = (CreateInvoice) dataProvider.getData(String.valueOf(Ordersquery.INVOICE));
        invoice.setInvoiceDt(new RestResource().dbDateFormatter(LocalDate.now().toString()) + " "
                + new RestResource().currentLocalTime());
        invoice.setDeliveryDt(new RestResource().dbDateFormatter(LocalDate.now().toString()) + " "
                + new RestResource().currentLocalTime());
        List<PosInvoiceItem> items = invoice.getPosInvoiceItems();
        if (!items.isEmpty()) {
            PosInvoiceItem item = items.get(0);
            item.setOrderId(orderId);
            item.setOrderNum(ordernumber);
            item.setInvoiceDt(new RestResource().dbDateFormatter(LocalDate.now().toString()) + " "
                    + new RestResource().currentLocalTime());
        }

        Response response = RestResource.post(Route.addIgstInventory, invoice);
        result.put("orderId", response.path("RESPONSE_BODY.id"));
        result.put("invoiceNumber", response.path("RESPONSE_BODY.posInvoiceItems[0].invoiceNum"));
        result.put("invoiceId", response.path("RESPONSE_BODY.posInvoiceItems[0].invoiceId"));
        result.put("orderNumber", response.path("RESPONSE_BODY.posInvoiceItems[0].orderNum"));
        System.out.println(result);

        return result;

    }

//    public Map<String,String> approveIGSTInvoice(String orderId,String orderNUmber)
//    {
//
//        Map<String, String> result = new HashMap<>();
//        HashMap<String, String> headers = new HashMap<>();
//        headers.put("authorization", data.get("Token"));
//        headers.put("Cookie", data.get("Cookie"));
//        headers.put("user-agent", "DTzzsSBD+sWVWz6/GUXmD/w283Q68LqYgt4dANUCJIfDcK+7YkI5m5HbgWyWjUuc");
//        headers.put("Host", "192.168.1.136:8080");
//        headers.put("content-type", "application/json");
//        headers.put("referer", "http://192.168.1.136");
//
//
//    }

    public Map<String, String> createMarginLockOrder_CGST() {

        Map<String, String> result = new HashMap<>();

        createPartsNewOrder = (CreatePartsNewOrder) dataProvider
                .getData(String.valueOf(Ordersquery.ADD_SWITCH_MARGINLOCK_CGST));
        createPartsNewOrder.setOrderDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
        createPartsNewOrder.setEtaDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
        createPartsNewOrder
                .setOrderEnqConfirmedDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());

        createPartsNewOrder.setCustomerName(dataProvider.getJsonData("CREDIT_LOCK_CUSTOMER_NAME"));
        createPartsNewOrder.setBtobCustomerId(dataProvider.getJsonData("CREDIT_LOCK_CUSTOMER_BTOB_ID"));
        createPartsNewOrder.setCustomerId(dataProvider.getJsonData("CREDIT_LOCK_CUSTOMER_BTOB_ID"));
        createPartsNewOrder.setCustomerCode(dataProvider.getJsonData("CREDIT_LOCK_CUSTOMER_CODE"));

        List<PartsOrderItem> items = createPartsNewOrder.getPosOrderItems();
        if (!items.isEmpty()) {
            PartsOrderItem item = items.get(0);
            item.setOrderDt(new RestResource().dbDateFormatter(LocalDate.now().toString()) + " "
                    + new RestResource().currentLocalTime());
            item.setBtobCustomerId(dataProvider.getJsonData("CREDIT_LOCK_CUSTOMER_BTOB_ID"));
            item.setCustomerCode(dataProvider.getJsonData("CREDIT_LOCK_CUSTOMER_CODE"));
        }

        Response response = RestResource.post(Route.createPartsOrder, createPartsNewOrder);

        result.put("orderNo", response.path("RESPONSE_BODY.orderNum"));
        result.put("orderId", response.path("RESPONSE_BODY.id"));
        return result;
    }

    public Map<String, String> createMarginLockOrder_IGST(Map<String, String> customerData) {

        Map<String, String> result = new HashMap<>();

        createPartsNewOrder = (CreatePartsNewOrder) dataProvider
                .getData(String.valueOf(Ordersquery.ADD_SWITCH_MARGINLOCK_IGST));
        createPartsNewOrder.setOrderDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
        createPartsNewOrder.setEtaDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
        createPartsNewOrder
                .setOrderEnqConfirmedDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());

        createPartsNewOrder.setCustomerName(customerData.get("CREDIT_LOCK_CUSTOMER_NAME"));
        createPartsNewOrder.setBtobCustomerId(customerData.get("CREDIT_LOCK_CUSTOMER_BTOB_ID"));
        createPartsNewOrder.setCustomerId(customerData.get("CREDIT_LOCK_CUSTOMER_BTOB_ID"));
        createPartsNewOrder.setCustomerCode(customerData.get("CREDIT_LOCK_CUSTOMER_CODE"));

        List<PartsOrderItem> items = createPartsNewOrder.getPosOrderItems();
        if (!items.isEmpty()) {
            PartsOrderItem item = items.get(0);
            item.setOrderDt(new RestResource().dbDateFormatter(LocalDate.now().toString()) + " "
                    + new RestResource().currentLocalTime());
            item.setBtobCustomerId(customerData.get("CREDIT_LOCK_CUSTOMER_BTOB_ID"));
            item.setCustomerCode(customerData.get("CREDIT_LOCK_CUSTOMER_CODE"));
        }

        Response response = RestResource.post(Route.createPartsOrder, createPartsNewOrder);

        result.put("orderNo", response.path("RESPONSE_BODY.orderNum"));
        result.put("orderId", response.path("RESPONSE_BODY.id"));
        return result;
    }

    public Map<String, String> noCreditLock() {

        Map<String, String> result = new HashMap<>();

        createPartsNewOrder = (CreatePartsNewOrder) dataProvider.getData(String.valueOf(Ordersquery.NO_CREDIT_LOCK));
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
        return result;
    }

    public Map<String, String> noCreditLockOrderMultipleQty() {

        Map<String, String> result = new HashMap<>();

        createPartsNewOrder = (CreatePartsNewOrder) dataProvider.getData(String.valueOf(Ordersquery.NO_CREDIT_LOCK));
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
            item.setOrderQty(14);

        }

        Response response = RestResource.post(Route.createPartsOrder, createPartsNewOrder);

        result.put("orderNo", response.path("RESPONSE_BODY.orderNum"));
        result.put("orderId", response.path("RESPONSE_BODY.id"));
        return result;
    }

    public Map<String, String> noCreditLock_Order_For_KooversBranchType_User(Map<String, String> data1) {

        Map<String, String> result = new HashMap<>();

        createPartsNewOrder = (CreatePartsNewOrder) dataProvider.getData(String.valueOf(Ordersquery.NO_CREDIT_LOCK));
        createPartsNewOrder.setOrderDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
        createPartsNewOrder.setEtaDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
        createPartsNewOrder
                .setOrderEnqConfirmedDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
        createPartsNewOrder.setCustomerName(data1.get("CREDIT_NO_LOCK_CUSTOMER_NAME"));
        createPartsNewOrder.setBtobCustomerId(data1.get("CREDIT_NO_LOCK_CUSTOMER_BTOB_ID"));
        createPartsNewOrder.setCustomerId(data1.get("CREDIT_NO_LOCK_CUSTOMER_BTOB_ID"));
        createPartsNewOrder.setCustomerCode(data1.get("CREDIT_NO_LOCK_CUSTOMER_CODE"));

        List<PartsOrderItem> items = createPartsNewOrder.getPosOrderItems();
        if (!items.isEmpty()) {
            PartsOrderItem item = items.get(0);
            item.setOrderDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
            item.setEtaDate(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
            item.setBtobCustomerId(data1.get("CREDIT_NO_LOCK_CUSTOMER_BTOB_ID"));
            item.setCustomerCode(data1.get("CREDIT_NO_LOCK_CUSTOMER_CODE"));

        }

        Response response = RestResource.post(Route.createPartsOrder, createPartsNewOrder);

        result.put("orderNo", response.path("RESPONSE_BODY.orderNum"));
        result.put("orderId", response.path("RESPONSE_BODY.id"));
        return result;
    }

    public Map<String, String> getMaterialStock(String matId) {

        Map<String, String> result = new HashMap<>();

        Map<String, String> responseData = new HashMap<>();
        System.out.println(Route.getMaterialStock + matId);
        Response response = RestResource.get(Route.getMaterialStock + matId);
        String res = response.getBody().asString();
        JsonPath jsonPath = new JsonPath(res);
        List<Object> responseBodyList = jsonPath.getList("RESPONSE_BODY");
        int j = 1;
        for (int i = 0; i < responseBodyList.size(); i++) {
            String materialId = jsonPath.getString("RESPONSE_BODY[" + i + "].matAvailableQty");

            if (!materialId.equals("0.0")) {
                System.out.println("Material Stock " + j + ": " + materialId);
                responseData.put("Materialstock" + j, materialId);
                j = j + 1;
            }
        }
        return responseData;

    }

    public Map<String, String> createMultipleOrder_For_Add_Stock_Verification(Map<String, String> data1) {

        Map<String, String> result = new HashMap<>();

        createPartsNewOrder = (CreatePartsNewOrder) dataProvider.getData(String.valueOf(Ordersquery.NO_CREDIT_LOCK));
        createPartsNewOrder.setOrderDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
        createPartsNewOrder.setEtaDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
        createPartsNewOrder
                .setOrderEnqConfirmedDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
        createPartsNewOrder.setCustomerName(data1.get("CREDIT_NO_LOCK_CUSTOMER_NAME"));
        createPartsNewOrder.setBtobCustomerId(data1.get("CREDIT_NO_LOCK_CUSTOMER_BTOB_ID"));
        createPartsNewOrder.setCustomerId(data1.get("CREDIT_NO_LOCK_CUSTOMER_BTOB_ID"));
        createPartsNewOrder.setCustomerCode(data1.get("CREDIT_NO_LOCK_CUSTOMER_CODE"));

        List<PartsOrderItem> items = createPartsNewOrder.getPosOrderItems();
        if (!items.isEmpty()) {
            PartsOrderItem item = items.get(0);
            item.setOrderDt(new RestResource().dbDateFormatter(LocalDate.now().toString()) + " "
                    + new RestResource().currentLocalTime());
            item.setBtobCustomerId(data1.get("CREDIT_NO_LOCK_CUSTOMER_BTOB_ID"));
            item.setCustomerCode(data1.get("CREDIT_NO_LOCK_CUSTOMER_CODE"));

        }

        Response response = RestResource.post(Route.createPartsOrder, createPartsNewOrder);

        result.put("orderNo", response.path("RESPONSE_BODY.orderNum"));
        result.put("orderId", response.path("RESPONSE_BODY.id"));
        return result;
    }

    public Map<String, String> createHeadLightPartOrder(Map<String, String> data1, int value1, int value2) {

        Map<String, String> result = new HashMap<>();

        createPartsNewOrder = (CreatePartsNewOrder) dataProvider
                .getData(String.valueOf(Ordersquery.CREATE_HEAD_LIGHT_PART_ORDER));
        createPartsNewOrder.setOrderDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
        createPartsNewOrder.setEtaDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
        createPartsNewOrder
                .setOrderEnqConfirmedDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
        createPartsNewOrder.setCustomerName(data1.get("CREDIT_NO_LOCK_CUSTOMER_NAME"));
        createPartsNewOrder.setBtobCustomerId(data1.get("CREDIT_NO_LOCK_CUSTOMER_BTOB_ID"));
        createPartsNewOrder.setCustomerId(data1.get("CREDIT_NO_LOCK_CUSTOMER_BTOB_ID"));
        createPartsNewOrder.setCustomerCode(data1.get("CREDIT_NO_LOCK_CUSTOMER_CODE"));

        List<PartsOrderItem> items = createPartsNewOrder.getPosOrderItems();
        if (!items.isEmpty()) {
            PartsOrderItem item = items.get(0);
            item.setOrderQty(value1);
            item.setOrderDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
            item.setEtaDate(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
            item.setBtobCustomerId(data1.get("CREDIT_NO_LOCK_CUSTOMER_BTOB_ID"));
            item.setCustomerCode(data1.get("CREDIT_NO_LOCK_CUSTOMER_CODE"));

            PartsOrderItem item1 = items.get(1);
            item1.setOrderQty(value2);
            item1.setOrderDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
            item1.setEtaDate(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
            item1.setBtobCustomerId(data1.get("CREDIT_NO_LOCK_CUSTOMER_BTOB_ID"));
            item1.setCustomerCode(data1.get("CREDIT_NO_LOCK_CUSTOMER_CODE"));

        }

        Response response = RestResource.post(Route.createPartsOrder, createPartsNewOrder);

        result.put("orderNo", response.path("RESPONSE_BODY.orderNum"));
        result.put("orderId", response.path("RESPONSE_BODY.id"));
        return result;
    }

    public Map<String, String> noCreditLock_Igst(Map<String, String> data1) {

        Map<String, String> result = new HashMap<>();

        createPartsNewOrder = (CreatePartsNewOrder) dataProvider.getData(String.valueOf(Ordersquery.NO_CREDIT_LOCK));
        createPartsNewOrder.setOrderDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
        createPartsNewOrder.setEtaDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
        createPartsNewOrder
                .setOrderEnqConfirmedDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
        createPartsNewOrder.setCustomerName(data1.get("CREDIT_NO_LOCK_CUSTOMER_NAME"));
        createPartsNewOrder.setBtobCustomerId(data1.get("CREDIT_NO_LOCK_CUSTOMER_BTOB_ID"));
        createPartsNewOrder.setCustomerId(data1.get("CREDIT_NO_LOCK_CUSTOMER_BTOB_ID"));
        createPartsNewOrder.setCustomerCode(data1.get("CREDIT_NO_LOCK_CUSTOMER_CODE"));

        List<PartsOrderItem> items = createPartsNewOrder.getPosOrderItems();
        if (!items.isEmpty()) {
            PartsOrderItem item = items.get(0);
            item.setOrderDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
            item.setEtaDate(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
            item.setBtobCustomerId(data1.get("CREDIT_NO_LOCK_CUSTOMER_BTOB_ID"));
            item.setCustomerCode(data1.get("CREDIT_NO_LOCK_CUSTOMER_CODE"));

        }

        Response response = RestResource.post(Route.createPartsOrder, createPartsNewOrder);

        result.put("orderNo", response.path("RESPONSE_BODY.orderNum"));
        result.put("orderId", response.path("RESPONSE_BODY.id"));
        return result;
    }

    public Response addIGSTInventory() {

        Map<String, String> result = new HashMap<>();

        addInventory = (AddInventory[]) dataProvider.getData(String.valueOf(Ordersquery.IGST_ORDER));
        for (AddInventory newaddInventory : addInventory) {
            newaddInventory.setBatchGoodsReceivedDate(LocalDate.now().toString());
            newaddInventory.setVdrInvoiceDt(LocalDate.now().toString());
        }

        Response response = RestResource.post(Route.addInventory, addInventory);
        return response;

    }

    public Response addHeadLight_Kit() {

        Map<String, String> result = new HashMap<>();

        addInventory = (AddInventory[]) dataProvider.getData(String.valueOf(Ordersquery.ADD_HEAD_LIGHT_KIT));
        for (AddInventory newaddInventory : addInventory) {
            newaddInventory.setBatchGoodsReceivedDate(LocalDate.now().toString());
            newaddInventory.setVdrInvoiceDt(LocalDate.now().toString());
        }

        Response response = RestResource.post(Route.addInventory, addInventory);
        return response;

    }

    public Response addEnginOil_20W50(String rackNumber) {

        Map<String, String> result = new HashMap<>();

        addInventory = (AddInventory[]) dataProvider.getData(String.valueOf(Ordersquery.ADD_ENGIN_OIL_20W50));

        for (AddInventory newaddInventory : addInventory) {
            newaddInventory.setRackNumber(rackNumber);
            newaddInventory.setBatchGoodsReceivedDate(LocalDate.now().toString());
            newaddInventory.setVdrInvoiceDt(LocalDate.now().toString());
        }

        Response response = RestResource.post(Route.addInventory, addInventory);
        return response;

    }

    public Map<String, String> CreateInsuranceEstimateOrder() {
        Response data = null;
        HashMap<String, String> result = new HashMap<>();
        try {
            HashMap<String, String> headers = new HashMap<>();
            headers.put("Content-Type", "application/json");
            orders = (Orders) dataProvider.getData(String.valueOf(Ordersquery.INSURANCE_ORDER));
            orders.setSoDt(new RestResource().dbDateFormatter(LocalDate.now().toString()) + " "
                    + new RestResource().currentLocalTime());

            data = RestResource.post(Route.createOrder, headers, orders);
            result.put("orderNumber", data.path("RESPONSE_BODY.soNum"));
//            result.put("customerName", data.path("RESPONSE_BODY.customerName"));
//            result.put("orderDate", data.path("RESPONSE_BODY.soDt"));
//            result.put("CustomerId", data.path("RESPONSE_BODY.btobCustomerId"));
//            result.put("materialName", data.path("RESPONSE_BODY.salesOrderItems[0].matName"));
//            result.put("partCode", data.path("RESPONSE_BODY.salesOrderItems[0].partscode"));
//            result.put("totalPrice", data.path("RESPONSE_BODY.salesOrderItems[0].totalPrice"));
//            result.put("carName", data.path("RESPONSE_BODY.salesOrderItems[0].make"));
//            result.put("id",data.path("RESPONSE_BODY.id"));
//            result.put("statusCode", data.statusCode() + "");
//            result.put("orderId",data.path("RESPONSE_BODY.id"));

        } catch (Exception e) {
            e.printStackTrace();
        }
        return result;
    }

    public Map<String, String> createInsuranceOrder(String estimateOrderNo) {

        Map<String, String> result = new HashMap<>();

        createInsuranceOrder = (CreateInsuranceOrder) dataProvider
                .getData(String.valueOf(Ordersquery.CREATE_INSURANCE_ORDER));
        createInsuranceOrder.setOrderDt(new RestResource().dbDateFormatter(LocalDate.now().toString()) + " "
                + new RestResource().currentLocalTime());
        createInsuranceOrder.setEtaDt(new RestResource().dbDateFormatter(LocalDate.now().toString()) + " "
                + new RestResource().currentLocalTime());
        createInsuranceOrder.setOrderEnqConfirmedDt(new RestResource().dbDateFormatter(LocalDate.now().toString()) + " "
                + new RestResource().currentLocalTime());

        ArrayList<PosOrderItem> items = createInsuranceOrder.getPosOrderItems();
        if (!items.isEmpty()) {
            PosOrderItem item = items.get(0);
            item.setOrderDt(new RestResource().dbDateFormatter(LocalDate.now().toString()) + " "
                    + new RestResource().currentLocalTime());
            item.setOrderEnqNum(estimateOrderNo);
            item.setEtaDate(new RestResource().dbDateFormatter(LocalDate.now().toString()) + " "
                    + new RestResource().currentLocalTime());

        }
        createInsuranceOrder.setOrderEnqNum(estimateOrderNo);
        createInsuranceOrder
                .setNotificationMessage("Confirmed Order has been created for the Estimate No:" + estimateOrderNo);

        Response response = RestResource.post(Route.createPartsOrder, createInsuranceOrder);

        result.put("orderNo", response.path("RESPONSE_BODY.orderNum"));
        // result.put("orderId",response.path("RESPONSE_BODY.id"));
        return result;

    }

    public enum INVOICE_STATUS {
        CREDIT_LOCK, NO_CREDIT_LOCK;
    }

    public Map<String, String> createInvoice(String orderId, String ordernumber, INVOICE_STATUS status) {

        Map<String, String> result = new HashMap<>();

        invoice = (CreateInvoice) dataProvider.getData(String.valueOf(Ordersquery.CREATE_INVOICE_WITH_CREDIT_LOCK));
        invoice.setInvoiceDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
        invoice.setDeliveryDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
        if (status.equals(INVOICE_STATUS.NO_CREDIT_LOCK)) {
            invoice.setCustomerId(dataProvider.getJsonData("CREDIT_NO_LOCK_CUSTOMER_BTOB_ID"));
            invoice.setBtobCustomerId(dataProvider.getJsonData("CREDIT_NO_LOCK_CUSTOMER_BTOB_ID"));
            invoice.setCustomerName(dataProvider.getJsonData("CREDIT_NO_LOCK_CUSTOMER_NAME"));
            invoice.setCustomerCode(dataProvider.getJsonData("CREDIT_NO_LOCK_CUSTOMER_CODE"));
            invoice.setInvoiceStatus("INVOICED");

            List<PosInvoiceItem> items = invoice.getPosInvoiceItems();
            if (!items.isEmpty()) {
                PosInvoiceItem item = items.get(0);
                item.setOrderId(orderId);
                item.setOrderNum(ordernumber);
                item.setIsMarginLock("N");
                item.setInvoiceDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
                item.setCustomerId(dataProvider.getJsonData("CREDIT_NO_LOCK_CUSTOMER_BTOB_ID"));
                item.setCustomerName(dataProvider.getJsonData("CREDIT_NO_LOCK_CUSTOMER_NAME"));
                item.setCustomerCode(dataProvider.getJsonData("CREDIT_NO_LOCK_CUSTOMER_CODE"));

            }
        }
        if (status.equals(INVOICE_STATUS.CREDIT_LOCK)) {
            invoice.setCustomerId(dataProvider.getJsonData("CREDIT_LOCK_CUSTOMER_BTOB_ID"));
            invoice.setBtobCustomerId(dataProvider.getJsonData("CREDIT_LOCK_CUSTOMER_BTOB_ID"));
            invoice.setCustomerName(dataProvider.getJsonData("CREDIT_LOCK_CUSTOMER_NAME"));
            invoice.setCustomerCode(dataProvider.getJsonData("CREDIT_LOCK_CUSTOMER_CODE"));

            List<PosInvoiceItem> items = invoice.getPosInvoiceItems();
            if (!items.isEmpty()) {
                PosInvoiceItem item = items.get(0);
                item.setOrderId(orderId);
                item.setOrderNum(ordernumber);
                item.setIsMarginLock("Y");
                item.setInvoiceDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
                item.setCustomerId(dataProvider.getJsonData("CREDIT_LOCK_CUSTOMER_BTOB_ID"));
                item.setCustomerName(dataProvider.getJsonData("CREDIT_LOCK_CUSTOMER_NAME"));
                item.setCustomerCode(dataProvider.getJsonData("CREDIT_LOCK_CUSTOMER_CODE"));

            }
        }

        Response response = RestResource.post(Route.salesInvoice, invoice);
        // System.out.println("response is " + response.getBody().asString());

        result.put("orderId", response.path("RESPONSE_BODY.id"));
        result.put("invoiceNumber", response.path("RESPONSE_BODY.posInvoiceItems[0].invoiceNum"));
        result.put("invoiceId", response.path("RESPONSE_BODY.posInvoiceItems[0].invoiceId"));
        result.put("orderNumber", response.path("RESPONSE_BODY.posInvoiceItems[0].orderNum"));
        result.put("totalPrice", response.path("RESPONSE_BODY.posInvoiceItems[0].totalPrice"));
        result.put("posInvoiceItemId", response.path("RESPONSE_BODY.posInvoiceItems[0].id"));

        // System.out.println("Parsed Invoice Data: " + result);

        return result;

    }

    public Map<String, String> createInvoice(String orderId, String ordernumber) {

        Map<String, String> result = new HashMap<>();

        invoice = (CreateInvoice) dataProvider.getData(String.valueOf(Ordersquery.INVOICE));
        invoice.setInvoiceDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
        invoice.setDeliveryDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());

        invoice.setCustomerId(dataProvider.getJsonData("CREDIT_NO_LOCK_CUSTOMER_BTOB_ID"));
        invoice.setBtobCustomerId(dataProvider.getJsonData("CREDIT_NO_LOCK_CUSTOMER_BTOB_ID"));
        invoice.setCustomerName(dataProvider.getJsonData("CREDIT_NO_LOCK_CUSTOMER_NAME"));
        invoice.setCustomerCode(dataProvider.getJsonData("CREDIT_NO_LOCK_CUSTOMER_CODE"));

        List<PosInvoiceItem> items = invoice.getPosInvoiceItems();
        if (!items.isEmpty()) {
            PosInvoiceItem item = items.get(0);
            item.setOrderId(orderId);
            item.setOrderNum(ordernumber);

            item.setInvoiceDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
            item.setCustomerId(dataProvider.getJsonData("CREDIT_NO_LOCK_CUSTOMER_BTOB_ID"));
            item.setCustomerName(dataProvider.getJsonData("CREDIT_NO_LOCK_CUSTOMER_NAME"));
            item.setCustomerCode(dataProvider.getJsonData("CREDIT_NO_LOCK_CUSTOMER_CODE"));

        }

        Response response = RestResource.post(Route.salesInvoice, invoice);
        // System.out.println("response is " + response.getBody().asString());

        result.put("orderId", response.path("RESPONSE_BODY.id"));
        result.put("invoiceNumber", response.path("RESPONSE_BODY.posInvoiceItems[0].invoiceNum"));
        result.put("invoiceId", response.path("RESPONSE_BODY.posInvoiceItems[0].invoiceId"));
        result.put("orderNumber", response.path("RESPONSE_BODY.posInvoiceItems[0].orderNum"));
        result.put("totalPrice", response.path("RESPONSE_BODY.posInvoiceItems[0].totalPrice"));
        result.put("posInvoiceItemId", response.path("RESPONSE_BODY.posInvoiceItems[0].id"));

        // System.out.println("Parsed Invoice Data: " + result);

        return result;

    }

    public Map<String, String> createCreditLockInvoice(Map<String, String> customerData, String invoiceAmount) {

        Map<String, String> result = new HashMap<>();

        invoice = (CreateInvoice) dataProvider.getData(String.valueOf(Ordersquery.CREDIT_LOCK_INVOICE));
        invoice.setInvoiceDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
        invoice.setDeliveryDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
        invoice.setInvoiceTotalAmount(Integer.valueOf(invoiceAmount));
        invoice.setInvoiceStatus("INVOICED");

        invoice.setCustomerId(customerData.get("CREDIT_LOCK_CUSTOMER_BTOB_ID"));
        invoice.setBtobCustomerId(customerData.get("CREDIT_LOCK_CUSTOMER_BTOB_ID"));
        invoice.setCustomerName(customerData.get("CREDIT_LOCK_CUSTOMER_NAME"));
        invoice.setCustomerCode(customerData.get("CREDIT_LOCK_CUSTOMER_CODE"));
        invoice.setPaymentType("CREDIT");
        List<PosInvoiceItem> items = invoice.getPosInvoiceItems();
        if (!items.isEmpty()) {
            PosInvoiceItem item = items.get(0);
            item.setOrderId("24916821");
            item.setOrderNum("113828");
            item.setInvoiceDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
            item.setInvoiceDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
            item.setCustomerId(customerData.get("CREDIT_LOCK_CUSTOMER_BTOB_ID"));
            item.setCustomerName(customerData.get("CREDIT_LOCK_CUSTOMER_NAME"));
            item.setCustomerCode(customerData.get("CREDIT_LOCK_CUSTOMER_CODE"));

        }

        Response response = RestResource.post(Route.salesInvoice, invoice);
        result.put("orderId", response.path("RESPONSE_BODY.id"));
        result.put("invoiceNumber", response.path("RESPONSE_BODY.posInvoiceItems[0].invoiceNum"));
        result.put("invoiceId", response.path("RESPONSE_BODY.posInvoiceItems[0].invoiceId"));
        result.put("orderNumber", response.path("RESPONSE_BODY.posInvoiceItems[0].orderNum"));
        System.out.println(result);

        return result;

    }

    public Map<String, String> createCreditLockInvoice(String orderId, String ordernumber) {

        Map<String, String> result = new HashMap<>();

        invoice = (CreateInvoice) dataProvider.getData(String.valueOf(Ordersquery.CREDIT_LOCK_INVOICE));
        invoice.setInvoiceDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
        invoice.setDeliveryDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
        List<PosInvoiceItem> items = invoice.getPosInvoiceItems();
        if (!items.isEmpty()) {
            PosInvoiceItem item = items.get(0);
            item.setOrderId(orderId);
            item.setOrderNum(ordernumber);
            item.setInvoiceDt(LocalDate.now().toString() + " " + new RestResource().currentLocalTime());
        }

        Response response = RestResource.post(Route.salesInvoice, invoice);
        result.put("orderId", response.path("RESPONSE_BODY.id"));
        result.put("invoiceNumber", response.path("RESPONSE_BODY.posInvoiceItems[0].invoiceNum"));
        result.put("invoiceId", response.path("RESPONSE_BODY.posInvoiceItems[0].invoiceId"));
        result.put("orderNumber", response.path("RESPONSE_BODY.posInvoiceItems[0].orderNum"));
        System.out.println(result);

        return result;

    }

    public Map<String, String> returnOrderInvoice(String orderId, String ordernumber, String invoiceNumber,
            String invoiceId) {

        Map<String, String> result = new HashMap<>();

        returnOrder = (ReturnOrder[]) dataProvider.getData(String.valueOf(Ordersquery.RETURN_ORDER));

        for (ReturnOrder newreturnOrder : returnOrder) {
            newreturnOrder.setInvoiceId(invoiceId);
            newreturnOrder.setInvoiceNum(invoiceNumber);
            newreturnOrder.setOrderId(orderId);
            newreturnOrder.setSalesOrderNum(ordernumber);
            newreturnOrder.setItemReturnDt(new RestResource().dbDateFormatter(LocalDate.now().toString()) + " "
                    + new RestResource().currentLocalTime());
            newreturnOrder.setVdrInvoiceDt(new RestResource().dbDateFormatter(LocalDate.now().toString()));
        }

        Response response = RestResource.post(Route.returnOrder, returnOrder);
        result.put("id", response.path("RESPONSE_BODY[0].id"));
        result.put("invoiceId", response.path("RESPONSE_BODY[0].invoiceId"));
        result.put("invoicenumber", response.path("RESPONSE_BODY[0].invoiceNum"));

        return result;

    }

    public Map<String, String> approveReturn(String id, String invoiceId, String invoiceNumber) {

        Map<String, String> result = new HashMap<>();

        approveReturns = (ApproveReturn[]) dataProvider.getData(String.valueOf(Ordersquery.APPROVE_RETURN));

        for (ApproveReturn approveReturn : approveReturns) {
            approveReturn.setApprovedDate(new RestResource().dbDateFormatter(LocalDate.now().toString()) + " "
                    + new RestResource().currentLocalTime());
            approveReturn.setId(id);
//            approveReturn.setInvoiceId(invoiceId);
//            approveReturn.setInvoiceNum(invoiceNumber);


        }
        System.out.println(approveReturns);

        Response response = RestResource.put(Route.approveReturn, approveReturns);
        return result;
    }

    public Map<String, String> getInvoiceDetails(String invoiceId) {

        Map<String, String> result = new HashMap<>();

        Response response = RestResource.get(String.format(Route.getInvoice, invoiceId));
        result.put("id", response.path("RESPONSE_BODY.posInvoiceItems[0].orderId"));
        result.put("invoiceId", response.path("RESPONSE_BODY.posInvoiceItems[0].invoiceId"));
        result.put("invoicenumber", response.path("RESPONSE_BODY.posInvoiceItems[0].invoiceNum"));

        return result;

    }

}