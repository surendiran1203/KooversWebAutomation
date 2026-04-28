package scenarios.stepDefinitions.Invoice;

import api.DataProvider;
import api.RestResource;
import api.applicationApi.ApiRegression;
import api.applicationApi.CreatePurchaseApi;
import api.applicationApi.CreatePurchaseOrderApi;
import api.applicationApi.InvoiceApi;
import context.ScenarioContext;
import context.TestContext;
import dbhelper.DbExecutor;
import io.cucumber.java.Scenario;
import io.cucumber.java.bs.A;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.it.Ma;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;
import pages.Customer.CustomerPage;
import pages.Invoice.CGST_SGST;
import pages.Invoice.ConsolidatedInvoice;
import pages.Invoice.IGSTPage;
import pages.Login.LoginPage;
import pages.Material_Dispatch.ConsolidatedCreditNotePage;
import pages.Material_Dispatch.CreditNotePage;
import utilities.ConfigLoader;

import javax.xml.crypto.Data;
import java.io.IOException;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static scenarios.stepDefinitions.Login.LoginStepDef.*;

public class ConsolidatedInvoiceStepDef {
    public ConsolidatedInvoice consolidatedInvoice;
    public Scenario scenario;
    public CGST_SGST cgstSgst;
    public IGSTPage igstPage;
    public ConfigLoader configLoader;
    public CustomerPage customerPage;
    public ScenarioContext scenarioContext;
    public ConsolidatedCreditNotePage consolidatedCreditNotePage;
    public LoginPage loginPage;


    public ConsolidatedInvoiceStepDef(TestContext context) {
        this.consolidatedCreditNotePage = context.consolidatedCreditNotePage;
        this.scenario = context.scenario;
        this.cgstSgst = context.cgst;
        this.igstPage = context.igstPage;
        this.loginPage = context.loginPage;
        this.configLoader = context.configLoader;
        this.consolidatedInvoice = context.consolidatedInvoice;
        this.customerPage = context.customerPage;
        this.scenarioContext = context.scenarioContext;
    }

    @Then("User click on ConsolidatedInvoice Button")
    public void userClickOnConsolidatedInvoiceButton() throws InterruptedException {
        Assert.assertTrue(consolidatedInvoice.verifyConsolidatedInvoice());
        consolidatedInvoice.clickConsolidatedInvoice();
        new InvoiceApi().addIGST_Inventory();
        Map<String, String> result = new InvoiceApi().createPartsOrder();
        scenario.log(result.toString());
//        CGST_SGST_StepDef.orderId = result.get("orderId");
//        CGST_SGST_StepDef.orderNo = result.get("orderNo");
        scenarioContext.setOrderNo(result.get("orderNo"));
        scenarioContext.setOrderId(result.get("orderId"));
//        Map<String,String> invoiceData = new InvoiceApi().createInvoice(orderId,result.get("orderNo"));
//        CGST_SGST_StepDef.invoiceNumber=invoiceData.get("invoiceNumber");
//        scenario.log("click on cgst-sgst button");
    }

    @Then("User click on ConsolidatedInvoice Button for credit Lock > Koovers Branch Type user")
    public void userClickOnConsolidatedInvoiceButtonForKooversBranchTypeUserWithCreditLock()
            throws InterruptedException {
        Assert.assertTrue(consolidatedInvoice.verifyConsolidatedInvoice());
        consolidatedInvoice.clickConsolidatedInvoice();
        new InvoiceApi().addIGST_Inventory();

        Map<String, String> result = new InvoiceApi()
                .noCreditLock_Order_For_KooversBranchType_User(scenarioContext.getCgstCreditLockCustomer());
        scenario.log(result.toString());
//        CGST_SGST_StepDef.orderId = result.get("orderId");
//        CGST_SGST_StepDef.orderNo = result.get("orderNo");
        scenarioContext.setOrderId(result.get("orderId"));
        scenarioContext.setOrderNo(result.get("orderNo"));
//        Map<String,String> invoiceData = new InvoiceApi().createInvoice(orderId,result.get("orderNo"));
//        CGST_SGST_StepDef.invoiceNumber=invoiceData.get("invoiceNumber");
//        scenario.log("click on cgst-sgst button");
    }

    @Then("User click on ConsolidatedInvoice Button for credit Lock")
    public void userClickOnConsolidatedInvoiceButton_For_CreditLock() throws InterruptedException {
        Assert.assertTrue(consolidatedInvoice.verifyConsolidatedInvoice());
        consolidatedInvoice.clickConsolidatedInvoice();
        new InvoiceApi().addIGST_Inventory();
        Map<String, String> headLightPart = new InvoiceApi().getMaterialStock("SU-1402");
        Map<String, String> enginOil = new InvoiceApi().getMaterialStock("F002H23003");
        System.out.println(headLightPart + "    " + enginOil);
        double headLight = Double.parseDouble(headLightPart.get("Materialstock1"));
        double enginOil1 = Double.parseDouble(enginOil.get("Materialstock1"));
        double enginOil2 = Double.parseDouble(enginOil.get("Materialstock2"));

        if ((headLight == 0) || (headLight < 10.0)) {
            System.out.println("adding the headlight stock");
            new InvoiceApi().addHeadLight_Kit();
        }
//        if(enginOil.get("Material Stock 1").equals(0.0) && Double.parseDouble(enginOil.get("Material Stock 1"))>9.0)
//        {
//            new InvoiceApi().addEnginOil_20W50("P3");
//        }
//        if(enginOil.get("Material Stock 2").equals(0.0) && Double.parseDouble(enginOil.get("Material Stock 2"))>1)
//        {
//            new InvoiceApi().addEnginOil_20W50("P3");
//        }

        if (enginOil1 == 0.0 || enginOil1 < enginOil2) {
            System.out.println("adding the engin stock to P3 rack");
            new InvoiceApi().addEnginOil_20W50("P3");
        }
        double dataValue = Double.parseDouble(new InvoiceApi().getMaterialStock("F002H23003").get("Materialstock1"));
        scenarioContext.setStockQtyValue(String.valueOf(dataValue));
        System.out.println("######### The Stock Qty Value is " + dataValue);

        int headLightValue1 = 0;
        int enginOilValue1 = 0;
        if (headLight > 10 && enginOil1 > 10) {
            headLightValue1 = 10;
            enginOilValue1 = (int) (enginOil1 + 3);
        }

        Map<String, String> result = new InvoiceApi()
                .createHeadLightPartOrder(scenarioContext.getCgstCreditLockCustomer(), headLightValue1, enginOilValue1);
        scenario.log(result.toString());
//        CGST_SGST_StepDef.orderId = result.get("orderId");
//        CGST_SGST_StepDef.orderNo = result.get("orderNo");
        scenarioContext.setOrderId(result.get("orderId"));
        scenarioContext.setOrderNo(result.get("orderNo"));
//        Map<String,String> invoiceData = new InvoiceApi().createInvoice(orderId,result.get("orderNo"));
//        CGST_SGST_StepDef.invoiceNumber=invoiceData.get("invoiceNumber");
//        scenario.log("click on cgst-sgst button");
    }

    @And("User click on Get Approval in Consolidated Invoice")
    public void userClickOnGetApprovalInConsolidatedInvoice() throws InterruptedException {
        scenario.log("clicking on get approval button");
        cgstSgst.getConsolidatedApproval();

    }

    @Then("User click on ConsolidatedInvoice Button for Margin Lock")
    public void userClickOnConsolidatedButtonForMarginLock() throws InterruptedException {
        Assert.assertTrue(consolidatedInvoice.verifyConsolidatedInvoice());
        consolidatedInvoice.clickConsolidatedInvoice();
        new InvoiceApi().addInventory();
        // new InvoiceApi().addGearOil_Inventory();
        new InvoiceApi().addIGST_Inventory();
        scenario.log("click on cgst-sgst button");
    }

    @Then("User click on ConsolidatedInvoice Button for no credit Lock")
    public void userClickOnConsolidateInvoiceForNoCreditLockButton() throws InterruptedException {
        Thread.sleep(1000);
        Assert.assertTrue(consolidatedInvoice.verifyConsolidatedInvoice());
        scenario.log("clicking on consolidated invoice button");
        consolidatedInvoice.clickConsolidatedInvoice();
        new InvoiceApi().addGearOil_Inventory();
        new InvoiceApi().addInventory();
        scenario.log("Added the OIl Filter to Material Inventory");
        Map<String, String> orderData = new InvoiceApi().noCreditLock();

//        CGST_SGST_StepDef.orderId = orderData.get("orderId");
//        CGST_SGST_StepDef.orderNo = orderData.get("orderNo");
        scenarioContext.setOrderId(orderData.get("orderId"));
        scenarioContext.setOrderNo(orderData.get("orderNo"));
        scenario.log("Created the Order and orderId is " + orderData.get("orderId") + " and Order number is "
                + orderData.get("orderNo"));

    }

    @Then("User click on ConsolidatedInvoice Button for no credit Lock with multiple qty")
    public void userClickOnConsolidateInvoiceForNoCreditLockButton_with_multiple_qty() throws InterruptedException {
        Thread.sleep(1000);
        Assert.assertTrue(consolidatedInvoice.verifyConsolidatedInvoice());
        scenario.log("clicking on consolidated invoice button");
        consolidatedInvoice.clickConsolidatedInvoice();
        new InvoiceApi().addGearOil_Inventory();
        new InvoiceApi().addInventory();
        scenario.log("Added the OIl Filter to Material Inventory");
        Map<String, String> orderData = new InvoiceApi().noCreditLockOrderMultipleQty();
//        CGST_SGST_StepDef.orderId = orderData.get("orderId");
//        CGST_SGST_StepDef.orderNo = orderData.get("orderNo");
        scenarioContext.setOrderId(orderData.get("orderId"));
        scenarioContext.setOrderNo(orderData.get("orderNo"));
        scenario.log("Created the Order and orderId is " + orderData.get("orderId") + " and Order number is "
                + orderData.get("orderNo"));

    }

    @Then("User click on ConsolidatedInvoice Button for no credit Lock > Koovers Branch Type user")
    public void userClickOnConsolidateInvoiceForNoCreditLockButton_Koovers_Branch_Type_user()
            throws InterruptedException {
        Thread.sleep(1000);
        Assert.assertTrue(consolidatedInvoice.verifyConsolidatedInvoice());
        scenario.log("clicking on consolidated invoice button");
        consolidatedInvoice.clickConsolidatedInvoice();
        new InvoiceApi().addGearOil_Inventory();
        new InvoiceApi().addInventory();
        scenario.log("Added the OIl Filter to Material Inventory");
        Map<String, String> orderData = new InvoiceApi()
                .noCreditLock_Order_For_KooversBranchType_User(scenarioContext.getCgstNoCreditLockCustomer());
//        CGST_SGST_StepDef.orderId = orderData.get("orderId");
//        CGST_SGST_StepDef.orderNo = orderData.get("orderNo");
        scenarioContext.setOrderNo(orderData.get("orderNo"));
        scenarioContext.setOrderId(orderData.get("orderId"));
        scenario.log("Created the Order and orderId is " + orderData.get("orderNo") + " and Order number is "
                + orderData.get("orderId"));

    }

    @Then("User click on ConsolidatedInvoice Button for no credit Lock > IGST")
    public void userClickOnConsolidateInvoiceForNoCreditLockButton_IGST() throws InterruptedException, IOException {

        Thread.sleep(1000);
        Assert.assertTrue(consolidatedInvoice.verifyConsolidatedInvoice());
        scenario.log("clicking on consolidated invoice button");
        consolidatedInvoice.clickConsolidatedInvoice();

        new InvoiceApi().addGearOil_Inventory();
        new InvoiceApi().addInventory();
        scenario.log("Added the OIl Filter to Material Inventory");
        Map<String, String> result = new InvoiceApi().noCreditLock_Igst(scenarioContext.getIgstNoCreditLockCustomer());
        scenario.log("the order details are " + result);

//        CGST_SGST_StepDef.orderId = result.get("orderId");
//        CGST_SGST_StepDef.orderNo = result.get("orderNo");
        scenarioContext.setOrderId(result.get("orderId"));
        scenarioContext.setOrderNo(result.get("orderNo"));
        scenario.log("Created the Order and orderId is " + result.get("orderId"));

    }

    @Then("User click on ConsolidatedInvoice Button for no credit Lock > TOD-MAHINDRA > IGST")
    public void userClickOnConsolidateInvoiceForNoCreditLockButton_IGST_TOD_MAHINDRA()
            throws InterruptedException, IOException {

        Thread.sleep(1000);
        Assert.assertTrue(consolidatedInvoice.verifyConsolidatedInvoice());
        scenario.log("clicking on consolidated invoice button");
        consolidatedInvoice.clickConsolidatedInvoice();

        new InvoiceApi().addGearOil_Inventory();
        new InvoiceApi().addInventory();
        scenario.log("Added the OIl Filter to Material Inventory");
        Map<String, String> result = new InvoiceApi().noCreditLock_Igst(scenarioContext.getIgstNoCreditLockCustomer());
        scenario.log("the order details are " + result);
        Assert.assertEquals("200", new InvoiceApi().addCustomerPriceList(scenarioContext.getIgstNoCreditLockCustomer(),
                InvoiceApi.CreditLockData.WITHOUT_CREDIT_LOCK, "MAHINDRA"));

//        CGST_SGST_StepDef.orderId = result.get("orderId");
//        CGST_SGST_StepDef.orderNo = result.get("orderNo");
        scenarioContext.setOrderId(result.get("orderId"));
        scenarioContext.setOrderNo(result.get("orderNo"));
        scenario.log("Created the Order and orderId is " + result.get("orderId"));

    }

    @Then("User click on ConsolidatedInvoice Button for credit Lock > IGST")
    public void userClickOnConsolidateInvoiceForCreditLockButton_IGST() throws InterruptedException, IOException {

        Thread.sleep(1000);
        Assert.assertTrue(consolidatedInvoice.verifyConsolidatedInvoice());
        scenario.log("clicking on consolidated invoice button");
        consolidatedInvoice.clickConsolidatedInvoice();

        new InvoiceApi().addGearOil_Inventory();
        new InvoiceApi().addInventory();
        scenario.log("Added the OIl Filter to Material Inventory");
        // Map<String, String> result = new
        // InvoiceApi().createPartsOrder_IGST(igstCreditLockCustomer);
        Map<String, String> result = new InvoiceApi()
                .createPartsOrder_IGST(scenarioContext.getIgstCreditLockCustomer());
        scenario.log("the order details are " + result);

//        CGST_SGST_StepDef.orderId = result.get("orderId");
//        CGST_SGST_StepDef.orderNo = result.get("orderNo");
        scenarioContext.setOrderId(result.get("orderId"));
        scenarioContext.setOrderNo(result.get("orderNo"));
        scenario.log("Created the Order and orderId is " + scenarioContext.getOrderId());

    }

    @Then("User click on ConsolidatedInvoice Button for credit Lock > TOD-TOYOTA > IGST")
    public void userClickOnConsolidateInvoiceForCreditLockButton_TOD_TOYOTA_IGST()
            throws InterruptedException, IOException {

        Thread.sleep(1000);
        Assert.assertTrue(consolidatedInvoice.verifyConsolidatedInvoice());
        scenario.log("clicking on consolidated invoice button");
        consolidatedInvoice.clickConsolidatedInvoice();

        new InvoiceApi().addGearOil_Inventory();
        new InvoiceApi().addInventory();
        scenario.log("Added the OIl Filter to Material Inventory");
        // Map<String, String> result = new
        // InvoiceApi().createPartsOrder_IGST(igstCreditLockCustomer);
        Map<String, String> result = new InvoiceApi()
                .createPartsOrder_IGST(scenarioContext.getIgstCreditLockCustomer());
        scenario.log("the order details are " + result);
        Assert.assertEquals("200", new InvoiceApi().addCustomerPriceList(scenarioContext.getIgstCreditLockCustomer(),
                InvoiceApi.CreditLockData.WITH_CREDIT_LOCK, "TOYOTA"));
//        CGST_SGST_StepDef.orderId = result.get("orderId");
//        CGST_SGST_StepDef.orderNo = result.get("orderNo");
        scenarioContext.setOrderId(result.get("orderId"));
        scenarioContext.setOrderNo(result.get("orderNo"));
        scenario.log("Created the Order and orderId is " + scenarioContext.getOrderId());

    }

    @Then("User click on ConsolidatedInvoice Button for credit Lock > TOD-MAHINDRA > IGST")
    public void userClickOnConsolidateInvoiceForCreditLockButton_TOD_MAHINDRA_IGST()
            throws InterruptedException, IOException {

        Thread.sleep(1000);
        Assert.assertTrue(consolidatedInvoice.verifyConsolidatedInvoice());
        scenario.log("clicking on consolidated invoice button");
        consolidatedInvoice.clickConsolidatedInvoice();

        new InvoiceApi().addGearOil_Inventory();
        new InvoiceApi().addInventory();
        scenario.log("Added the OIl Filter to Material Inventory");
        // Map<String, String> result = new
        // InvoiceApi().createPartsOrder_IGST(igstCreditLockCustomer);
        Map<String, String> result = new InvoiceApi()
                .createPartsOrder_IGST(scenarioContext.getIgstCreditLockCustomer());
        scenario.log("the order details are " + result);
        Assert.assertEquals("200", new InvoiceApi().addCustomerPriceList(scenarioContext.getIgstCreditLockCustomer(),
                InvoiceApi.CreditLockData.WITH_CREDIT_LOCK, "MAHINDRA"));
//        CGST_SGST_StepDef.orderId = result.get("orderId");
//        CGST_SGST_StepDef.orderNo = result.get("orderNo");
        scenarioContext.setOrderId(result.get("orderId"));
        scenarioContext.setOrderNo(result.get("orderNo"));
        scenario.log("Created the Order and orderId is " + scenarioContext.getOrderId());

    }

    // CREDIT LOCK , MARGIN LOCK
    @Then("User click on ConsolidatedInvoice Button for margin Lock > IGST")
    public void userClickOnConsolidateInvoiceForMarginLockButton_IGST() throws InterruptedException, IOException {

        Thread.sleep(1000);
        Assert.assertTrue(consolidatedInvoice.verifyConsolidatedInvoice());
        scenario.log("clicking on consolidated invoice button");
        consolidatedInvoice.clickConsolidatedInvoice();

        new InvoiceApi().add_Swich_Inventory_MarginLock_IGST();

        scenario.log("Added the OIl Filter to Material Inventory");
        Map<String, String> result = new InvoiceApi().createMarginLockOrder_IGST(igstCreditLockCustomer);
        scenario.log("the order details are " + result);

        scenarioContext.setOrderId(result.get("orderId"));
        scenario.log("Created the Order and orderId is " + scenarioContext.getOrderId());

    }

    @Then("User click on ConsolidatedInvoice Button for modify invoice")
    public void userClickOnConsolidatedInvoiceButtonForModifyInvoice() throws InterruptedException {
        Assert.assertTrue(consolidatedInvoice.verifyConsolidatedInvoice());
        consolidatedInvoice.clickConsolidatedInvoice();
        scenario.log("clicked on consolidated invoice button");
        new InvoiceApi().addInventory();
        scenario.log("adding the oil filter to material inventory");
        Map<String, String> result = new InvoiceApi().createPartsOrder();
        System.out.println(result);
        String orderId = result.get("orderId");
        scenario.log("Creating the oil filter order  and order number is " + orderId);
        Map<String, String> invoiceData = new InvoiceApi().createInvoice(orderId, result.get("orderNo"));
        scenarioContext.setInvoiceNumberData(invoiceData.get("invoiceNumber"));
        scenario.log("Created invoice and invoice number is " + scenarioContext.getInvoiceNumberData());
        scenario.log("click on cgst-sgst button");
    }

    @Then("User click on ConsolidatedInvoice Button for modify Amount")
    public void userClickOnConsolidatedInvoiceButtonForModifyAmount() throws InterruptedException {
        Assert.assertTrue(consolidatedInvoice.verifyConsolidatedInvoice());
        consolidatedInvoice.clickConsolidatedInvoice();
        scenario.log("clicked on consolidated invoice button");
        new InvoiceApi().addInventory();
        scenario.log("adding the oil filter to material inventory");
        Map<String, String> result = new InvoiceApi().createPartsOrder();
        scenario.log(result.toString());

//        String orderId = result.get("orderId");
//        scenario.log("Creating the oil filter order  and order number is " + orderId);
//        Map<String, String> invoiceData = new InvoiceApi().createInvoice(orderId, result.get("orderNo"));
//        CGST_SGST_StepDef.invoiceNumber = invoiceData.get("invoiceNumber");
//        scenario.log("Created invoice and invoice number is " + CGST_SGST_StepDef.invoiceNumber);
//        scenario.log("click on cgst-sgst button");
    }

    @Then("User click on ConsolidatedInvoice")
    public void userClickOnConsolidatedInvoice() throws InterruptedException {
        Thread.sleep(1000);
        new InvoiceApi().addInventory();
        new InvoiceApi().addGearOil_Inventory();
        scenario.log("Adding the Oil Filter to the material inventory");

        Map<String, String> result = new InvoiceApi().createPartsOrder();
        System.out.println(result);
//        CGST_SGST_StepDef.orderId = result.get("orderId");
//        CGST_SGST_StepDef.orderNo = result.get("orderNo");
        scenarioContext.setOrderId(result.get("orderId"));
        scenarioContext.setOrderNo(result.get("orderNo"));
        Assert.assertTrue(consolidatedInvoice.verifyConsolidatedInvoice());
        consolidatedInvoice.clickConsolidatedInvoice();
    }

    @Then("User click on ConsolidatedInvoice Button for customer with outstanding data")
    public void userClickOnConsolidatedInvoiceButton_with_outstandingdata() throws InterruptedException {
        Assert.assertTrue(consolidatedInvoice.verifyConsolidatedInvoice());
        consolidatedInvoice.clickConsolidatedInvoice();
        new InvoiceApi().addIGST_Inventory();
        Map<String, String> result = new InvoiceApi()
                .createPartsOrder_For_OutStandingData(scenarioContext.getCustomerWithStandingData());
        scenario.log(result.toString());
//        CGST_SGST_StepDef.orderId = result.get("orderId");
//        CGST_SGST_StepDef.orderNo = result.get("orderNo");
        scenarioContext.setOrderNo(result.get("orderNo"));
        scenarioContext.setOrderId(result.get("orderId"));
//        Map<String,String> invoiceData = new InvoiceApi().createInvoice(orderId,result.get("orderNo"));
//        CGST_SGST_StepDef.invoiceNumber=invoiceData.get("invoiceNumber");
//        scenario.log("click on cgst-sgst button");
    }

    @And("User click on New Invoice and selects the Customer > Credit Lock for >0  and <=30 outstanding amount <= 1 lakh")
    public void customer_has_outstanding_balance_LT_1L_Days_GT0_LT30() throws InterruptedException {
        Map<String, String> data = new InvoiceApi()
                .createCreditLockInvoice(scenarioContext.getCustomerWithStandingData(), "9990");
        System.out.println("Invoice data ******************" + LocalDate.now().minusDays(6).toString());
        new DbExecutor().updateInvoiceDate(
                LocalDate.now().minusDays(6) + " " + new RestResource().currentLocalTime().toString(),
                data.get("invoiceNumber"));
        consolidatedInvoice.clickNewInvoiceButton();
        // cgstSgst.searchCustomer1(new
        // DataProvider().getJsonData("CREDIT_LOCK_CUSTOMER_NAME_ID"));

        cgstSgst.searchCustomer1(scenarioContext.getCustomerWithStandingData().get("CREDIT_LOCK_CUSTOMER_CODE"),
                scenarioContext.getCustomerWithStandingData().get("CREDIT_LOCK_CUSTOMER_NAME_ID"));
        scenario.log("entering the customer name");
        consolidatedInvoice.clickCreateInvoiceButton();

    }

    @Then("User click on  > Invoice > ConsolidatedInvoice")
    public void userClickOn_Invoice_Consolidated() throws InterruptedException {

        customerPage.waitFor();
        cgstSgst.Hamburger_icon();
        customerPage.waitFor();
        cgstSgst.clickInvoiceButton();
        scenario.log("clicking invoice button");

        Thread.sleep(1000);

        scenario.log("Adding the Oil Filter to the material inventory");

        Assert.assertTrue(consolidatedInvoice.verifyConsolidatedInvoice());
        consolidatedInvoice.clickConsolidatedInvoice();
    }

    @Then("User verifies the Hold invoice and create Consolidated invoice")
    public void userVerifiesTheHoldInvoiceAndCreateConsolidatedInvoice() throws InterruptedException {
        igstPage.selectConsolidatedCompanyBranch();
    }

    @Then("User verifies the Profit margin for one or more items \\(highlighted) is negative error message for Consolidated Invoice")
    public void userVerifiesTheProfitMarginForOneOrMoreItemsHighlightedIsNegativeErrorMessageForConsolidatedInvoice()
            throws InterruptedException {
        igstPage.verifyProfitMarginErrorMsgForConsolidatedInvoice(
                configLoader.getProperty("CGST_IGST.PROFIT_MARGIN_ERROR_MESSAGE"));
        scenario.log("Profit Margin Error Message is verifies");
    }

    @And("User click on New Invoice and selects the Customer")
    public void userClickOnNewInvoiceAndSelectsTheCustomer() throws InterruptedException {

        customerPage.refreshPage();
        consolidatedInvoice.clickNewInvoiceButton();
        // cgstSgst.searchCustomer1(new
        // DataProvider().getJsonData("CREDIT_LOCK_CUSTOMER_NAME"));
        cgstSgst.searchCustomer1(new DataProvider().getJsonData("CREDIT_LOCK_CUSTOMER_CODE"),
                new DataProvider().getJsonData("CREDIT_LOCK_CUSTOMER_NAME"));
        scenario.log("entering the customer name " + new DataProvider().getJsonData("CREDIT_LOCK_CUSTOMER_NAME"));
        consolidatedInvoice.clickCreateInvoiceButton();
    }

    @And("User click on New Invoice and selects the Customer > Credit Lock")
    public void userClickOnNewInvoiceAndSelectsTheCustomer_CreditLock() throws InterruptedException {
        consolidatedInvoice.clickNewInvoiceButton();
        // cgstSgst.searchCustomer1(new
        // DataProvider().getJsonData("CREDIT_LOCK_CUSTOMER_NAME_ID"));

        cgstSgst.searchCustomer1(new DataProvider().getJsonData("CREDIT_LOCK_CUSTOMER_CODE"),
                new DataProvider().getJsonData("CREDIT_LOCK_CUSTOMER_NAME_ID"));
        scenario.log("entering the customer name");
        consolidatedInvoice.clickCreateInvoiceButton();
    }

    @And("User click on New Invoice and selects the Customer > Credit Lock >IGST")
    public void userClickOnNewInvoiceAndSelectsTheCustomer_CreditLock_IGST() throws InterruptedException {
        consolidatedInvoice.clickNewInvoiceButton();
        // cgstSgst.searchCustomer1(scenarioContext.getIgstCreditLockCustomer().get("CREDIT_LOCK_CUSTOMER_NAME_ID"));
        cgstSgst.searchCustomer1(scenarioContext.getIgstCreditLockCustomer().get("CREDIT_LOCK_CUSTOMER_CODE"),
                scenarioContext.getIgstCreditLockCustomer().get("CREDIT_LOCK_CUSTOMER_NAME_ID"));
        scenario.log("entering the customer name");
        consolidatedInvoice.clickCreateInvoiceButton();
    }

    @And("User click on New Invoice and selects the Customer > No Credit Lock")
    public void userClickOnNewInvoiceAndSelectsTheCustomer_No_CreditLock() throws InterruptedException {
        consolidatedInvoice.clickNewInvoiceButton();
        // cgstSgst.searchCustomer1(new
        // DataProvider().getJsonData("CREDIT_NO_LOCK_CUSTOMER_NAME_ID"));

        cgstSgst.searchCustomer1(new DataProvider().getJsonData("CREDIT_NO_LOCK_CUSTOMER_CODE"),
                new DataProvider().getJsonData("CREDIT_NO_LOCK_CUSTOMER_NAME_ID"));

        scenario.log("entering the customer name");
        consolidatedInvoice.clickCreateInvoiceButton();
    }

    @And("User click on New Invoice and selects the Koovers Branch Type Customer > No Credit Lock > CGST")
    public void userClickOnNewInvoiceAndSelectsTheKooversBranchTypeCustomer_CreditLock() throws InterruptedException {
        consolidatedInvoice.clickNewInvoiceButton();
        // cgstSgst.searchCustomer1(scenarioContext.getCgstCreditLockCustomer().get("CREDIT_LOCK_CUSTOMER_NAME_ID"));

        cgstSgst.searchCustomer1(scenarioContext.getCgstCreditLockCustomer().get("CREDIT_LOCK_CUSTOMER_CODE"),
                scenarioContext.getCgstCreditLockCustomer().get("CREDIT_LOCK_CUSTOMER_NAME_ID"));

        scenario.log("entering the customer name");
        consolidatedInvoice.clickCreateInvoiceButton();
    }

    @And("User click on New Invoice and selects the Koovers Branch Type Customer > No Credit Lock")
    public void userClickOnNewInvoiceAndSelectsTheKooversBranchTypeCustomer_No_CreditLock()
            throws InterruptedException {
        consolidatedInvoice.clickNewInvoiceButton();
        // cgstSgst.searchCustomer1(scenarioContext.getCgstNoCreditLockCustomer().get("CREDIT_NO_LOCK_CUSTOMER_NAME_ID"));
        cgstSgst.searchCustomer1(scenarioContext.getCgstNoCreditLockCustomer().get("CREDIT_NO_LOCK_CUSTOMER_CODE"),
                scenarioContext.getCgstNoCreditLockCustomer().get("CREDIT_NO_LOCK_CUSTOMER_NAME_ID"));
        scenario.log("entering the customer name");
        consolidatedInvoice.clickCreateInvoiceButton();
    }

    @And("User click on New Invoice and selects the Customer > No Credit Lock and verifies the branch")
    public void userClickOnNewInvoiceAndSelectsTheCustomer_No_CreditLock_verifies_Branch() throws InterruptedException {
        consolidatedInvoice.clickNewInvoiceButton();
        // cgstSgst.searchCustomer1(new
        // DataProvider().getJsonData("CREDIT_NO_LOCK_CUSTOMER_NAME_ID"));
        cgstSgst.searchCustomer1(new DataProvider().getJsonData("CREDIT_NO_LOCK_CUSTOMER_CODE"),
                new DataProvider().getJsonData("CREDIT_NO_LOCK_CUSTOMER_NAME_ID"));
        scenario.log("entering the customer name");
        cgstSgst.verifyBranch("  KRSV Innovative Auto Solutions Pvt. Ltd   ");
    }

    @And("User click on New Invoice and selects the Customer > No Credit Lock >IGST")
    public void userClickOnNewInvoiceAndSelectsTheCustomer_No_CreditLock_IGST() throws InterruptedException {
        consolidatedInvoice.clickNewInvoiceButton();
        scenario.log("entering the customer name"
                + scenarioContext.getIgstNoCreditLockCustomer().get("CREDIT_NO_LOCK_CUSTOMER_CODE") + " "
                + scenarioContext.getIgstNoCreditLockCustomer().get("CREDIT_NO_LOCK_CUSTOMER_NAME_ID"));
        // cgstSgst.searchCustomer1(scenarioContext.getIgstNoCreditLockCustomer().get("CREDIT_NO_LOCK_CUSTOMER_NAME_ID"));
        cgstSgst.searchCustomer1(scenarioContext.getIgstNoCreditLockCustomer().get("CREDIT_NO_LOCK_CUSTOMER_CODE"),
                scenarioContext.getIgstNoCreditLockCustomer().get("CREDIT_NO_LOCK_CUSTOMER_NAME_ID"));
        scenario.log("entering the customer name");
        consolidatedInvoice.clickCreateInvoiceButton();
    }

//    @Then("User click on edit button and verifies the Amount")
//    public void userClickOnEditButtonAndVerifiesTheAmount() throws InterruptedException {
//        consolidatedInvoice.clickEditButton();
//        scenario.log("click on edit button in consolidated invoice button");
//        consolidatedCreditNotePage.verifyAfterApproval();
//    }

    @Then("User click on edit button and verifies the Amount > creditLock")
    public void userClickOnEditButtonAndVerifiesTheAmount_CreditLock() throws InterruptedException {
        consolidatedInvoice.clickEditButton(new DataProvider().getJsonData("CREDIT_LOCK_CUSTOMER_NAME_ID"),
                scenarioContext);
        scenario.log("click on edit button in consolidated invoice button");
        consolidatedCreditNotePage.verifyAfterApproval();
    }

    @Then("User click on edit button and verifies the Amount > no creditLock")
    public void userClickOnEditButtonAndVerifiesTheAmount_No_CreditLock() throws InterruptedException {
        consolidatedInvoice.clickEditButton(new DataProvider().getJsonData("CREDIT_NO_LOCK_CUSTOMER_NAME_ID"),
                scenarioContext);
        scenario.log("click on edit button in consolidated invoice button");
        consolidatedCreditNotePage.verifyAfterApproval();
    }

    @Then("User click on edit button and verifies the Amount > no creditLock > for Koovers Branch Type User")
    public void userClickOnEditButtonAndVerifiesTheAmount_No_CreditLock_For_KooversBranch_Type_user()
            throws InterruptedException {
        consolidatedInvoice.clickEditButton(
                scenarioContext.getCgstNoCreditLockCustomer().get("CREDIT_NO_LOCK_CUSTOMER_NAME_ID"), scenarioContext);
        scenario.log("click on edit button in consolidated invoice button");
        consolidatedCreditNotePage.verifyAfterApproval();
    }

    @Then("User click on edit button and verifies the Amount > no creditLock IGST")
    public void userClickOnEditButtonAndVerifiesTheAmount_No_CreditLock_IGST() throws InterruptedException {
        consolidatedInvoice.clickEditButton(
                scenarioContext.getIgstNoCreditLockCustomer().get("CREDIT_NO_LOCK_CUSTOMER_NAME_ID"), scenarioContext);
        scenario.log("click on edit button in consolidated invoice button");
        consolidatedCreditNotePage.verifyAfterApproval();
    }

    @Then("User click on edit button and verifies the Amount > creditLock IGST")
    public void userClickOnEditButtonAndVerifiesTheAmount_CreditLock_IGST() throws InterruptedException {
        consolidatedInvoice.clickEditButton(
                scenarioContext.getIgstCreditLockCustomer().get("CREDIT_LOCK_CUSTOMER_NAME_ID"), scenarioContext);
        scenario.log("click on edit button in consolidated invoice button");
        consolidatedCreditNotePage.verifyAfterApproval();
    }

    @And("User updates and verifies the default discount")
    public void userUpdatesTheDefaultDiscount() throws InterruptedException {
        Assert.assertTrue(consolidatedInvoice.addAndVerifyDiscount());

    }

    @And("User verify the CreditNote-TOD option in Printdropdown")
    public void userVerifyTheCreditNoteTODOptionInPrintdropdown() {
     //   consolidatedInvoice.changeTheRoleType_To_SalesAnalystAdmin();
        Assert.assertTrue(consolidatedInvoice.verifyAndClickCreateTodButton());

    }

    @And("User create a new creditnote-TOD")
    public void userCreateANewCreditnoteTOD() throws InterruptedException {
        consolidatedInvoice.enterTodDiscount();
        Assert.assertTrue(consolidatedInvoice.createNewCreditNoteTod());
    }

    @Then("User verifies the newly created CreditNoteTOD number")
    public void userverifiesTheNewlyCreatedCreditnoteTODNumber() {
        Assert.assertTrue(consolidatedInvoice.verifiCreditNoteNumberInCreditNoteTODDropDown());
    }

    @And("User places an Purchase Order")
    public void userPlacesAnPurachseOrder() {
        Map<String, String> data = new CreatePurchaseOrderApi().createPO_Order();
        Assert.assertNotNull(data);
        Assert.assertTrue(new CreatePurchaseOrderApi().addPoOrderStockToRack(data.get("poOrderItemId"),
                data.get("poOrderId"), scenarioContext));
    }

    @Then("User returns the Material and verifies the data in MatInventory table")
    public void userReturnsTheMaterialAndVerifiesTheDataInMatInventoryTable() {
        String id = new DbExecutor().fetchInvoiceId(scenarioContext.getOrderId());
        List<String> matStockresut = new DbExecutor().fetchIdAndStockRefId_material_stock_issue(id);
        new ApiRegression().returnItem(new DbExecutor().fetchInvoiceItemId(scenarioContext.getOrderId()));
        System.out.println("***********" + scenarioContext.getInvoicenumberValue());
        List<String> matInventoryresut = new DbExecutor()
                .fetchIdAndStockRefId_material_inventory(scenarioContext.getInvoicenumberValue());
        Assert.assertEquals(matStockresut.get(0), matInventoryresut.get(1));
        Assert.assertEquals(matStockresut.get(1), matInventoryresut.get(0));

    }

    @Then("User log into Sales Admin and searches the invoice")
    public void userLogIntoSalesAdminAndSearchesTheInvoice() throws InterruptedException {
        consolidatedCreditNotePage.createTOD(loginPage,scenarioContext);
    }

    @And("User chooses {string} in Payment Type")
    public void userChoosesInPaymentType(String paymentType) {
        consolidatedInvoice.ChoosePaymentType();
    }

    @And("User chooses {string} in Assign To")
    public void userChoosesInAssignTo(String arg0) {
        consolidatedInvoice.ChooseAssignTo("select");
    }

    @And("User chooses {string} in Shipping Address")
    public void userChoosesInShippingAddress(String arg0) {
        if(!arg0.equals('-')) {
            consolidatedInvoice.ChooseShippingAddress("select");
        }
    }

    @And("User deletes the Hold Invoice")
    public void UserDeletesHoldInvoice()
    {
        consolidatedCreditNotePage.clickDeleteHoldInvoice(scenarioContext);
    }

    @Then("User verifies the error message in hold and create invoice {string}")
    public void userVerifiesTheErrorMessageInHoldAndCreateInvoice(String type) throws InterruptedException {
        if(type.equals("CREATE_INVOICE"))
        {

            consolidatedCreditNotePage.clickSaveFromActionDropDown();
            consolidatedCreditNotePage.verifyErrorMessage(3);

        } else if (type.equals("HOLD_INVOICE"))
        {
            consolidatedCreditNotePage.clickHoldFromActionDropDown(scenarioContext);
            consolidatedCreditNotePage.verifyErrorMessage(2);
            cgstSgst.setCreditPaymentType();
            consolidatedInvoice.ChooseAssignTo("notSelect");

            consolidatedCreditNotePage.clickHoldFromActionDropDown(scenarioContext);
            consolidatedCreditNotePage.clickCreateInvoiceFromHoldInvoice(scenarioContext);
            consolidatedCreditNotePage.clickSaveLinkFromActionDropDown();
            consolidatedCreditNotePage.verifyErrorMessage(1);
            consolidatedInvoice.ChooseShippingAddress("notSelect");
            consolidatedCreditNotePage.clickSaveLinkFromActionDropDown();
            Assert.assertTrue(cgstSgst.verifyInvoiceSuccess1fullMessage(scenarioContext));

        }
    }

    @And("User verifies the {string} {string} {string} for special character")
    public void userVerifiesTheForSpecialCharacter(String customerPo, String invoiceNo, String vehicleNumber) {
        Assert.assertFalse(consolidatedInvoice.verifiedFields(customerPo, invoiceNo, vehicleNumber));
    }

    @Then("User verifies the {string}, {string} and {string}")
    public void userVerifiesTheAnd(String qty, String discount, String partCode) {
        Assert.assertFalse(consolidatedInvoice.verifyLineItemsFields(qty, discount, partCode));
    }

    @Then("User verifies the {string}")
    public void userVerifiesThe(String qty) {
        Assert.assertFalse(consolidatedInvoice.verifyQtyFields(qty));

    }
}
