package scenarios.stepDefinitions.MaterialDispatch;

import context.TestContext;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.testng.Assert;
import pages.BasePage;
import pages.Material_Dispatch.TelecallerDispatch;

public class Telecaller_DispatchStepDef {

    public TelecallerDispatch telecallerDispatch;
    public Scenario scenario;

    public Telecaller_DispatchStepDef(TestContext context) {
        this.telecallerDispatch = context.telecallerDispatch;
        this.scenario = context.scenario;
    }

    @Then("User click on Telecaller")
    public void userClickOnTelecaller() throws InterruptedException {

        scenario.log("Verifying the url");
        Assert.assertTrue(telecallerDispatch.clickTeleCaller());
        telecallerDispatch.verifyUrl();
    }

    @And("User enters the fromdate, todate and chooses invoice status as All")
    public void userEntersTheFromdateTodateAndChoosesInvoiceStatusAsAll() {
        telecallerDispatch.searchForInvoiceStatus(TelecallerDispatch.InvoiceStatus.ALL);
    }

    @And("User enters the fromdate, todate and chooses invoice status as READY TO DISPATCH")
    public void userEntersTheFromdateTodateAndChoosesInvoiceStatusAs_READY_TO_DISPATCH() {
        telecallerDispatch.searchForInvoiceStatus(TelecallerDispatch.InvoiceStatus.READY_TO_DISPATCH);
    }

    @And("User enters the fromdate, todate and chooses invoice status as DISPATCHED")
    public void userEntersTheFromdateTodateAndChoosesInvoiceDISPATCHED() {
        telecallerDispatch.searchForInvoiceStatus(TelecallerDispatch.InvoiceStatus.DISPATCHED);
    }

    @And("User enters the fromdate, todate and chooses invoice status as DELIVERED")
    public void userEntersTheFromdateTodateAndChoosesInvoiceDELIVERED() {
        telecallerDispatch.searchForInvoiceStatus(TelecallerDispatch.InvoiceStatus.DELIVERED);
    }

    @And("User enters the fromdate, todate and chooses invoice status as CANCELLED")
    public void userEntersTheFromdateTodateAndChoosesInvoice_CANCELLED() {
        telecallerDispatch.searchForInvoiceStatus(TelecallerDispatch.InvoiceStatus.CANCELLED);
    }

    @Then("User verifies the Invoice Status")
    public void userVerifiesTheInvoiceStatus() {
        Assert.assertTrue(telecallerDispatch.verifyInvoiceAllStatusData());
    }

    @Then("User verifies the READY TO DISPATCH Invoice Status")
    public void userVerifiesTheREADY_TO_DISPATC_HInvoiceStatus() {
        Assert.assertTrue(
                telecallerDispatch.verifyInvoiceStatusData(TelecallerDispatch.InvoiceStatus.READY_TO_DISPATCH));
    }

    @Then("User verifies the DISPATCHED Invoice Status")
    public void userVerifiesTheDISPATCHEDInvoiceStatus() {
        Assert.assertTrue(telecallerDispatch.verifyInvoiceStatusData(TelecallerDispatch.InvoiceStatus.DISPATCHED));
    }

    @Then("User verifies the DELIVERED Invoice Status")
    public void userVerifiesThe_DELIVERED_InvoiceStatus() {
        Assert.assertTrue(telecallerDispatch.verifyInvoiceStatusData(TelecallerDispatch.InvoiceStatus.DELIVERED));
    }

    @Then("User verifies the CANCELLED Invoice Status")
    public void userVerifiesThe_CANCELLED_InvoiceStatus() {
        Assert.assertTrue(telecallerDispatch.verifyInvoiceStatusData(TelecallerDispatch.InvoiceStatus.CANCELLED));
    }

    @And("User enters Date ,Invoice number and click on search button")
    public void userEntersDateInvoiceNumberAndClickOnSearchButton() {
        Assert.assertTrue(telecallerDispatch.invoiceSearch());
    }

    @Then("User verifies the invoice number in TeleCaller")
    public void userVerifiesTheInvoiceNumberInTeleCaller() {
        Assert.assertTrue(telecallerDispatch.verifyInvoiceNumber());
    }

    @Then("User verifies the invoice number in TeleCaller > Text Search")
    public void userVerifiesTheInvoiceNumberInTeleCaller_Text_Search() {
        Assert.assertTrue(telecallerDispatch.verifyInvoiceTextSearch());
    }

    @And("User enters the invoice in Text search text box")
    public void userEntersTheInvoiceInTextSearchTextBox() throws InterruptedException {
        Assert.assertTrue(telecallerDispatch.TextSearch());
    }

    @And("User Update Delivery status to Open")
    public void userClicksOnSelectDropdownAndChoosesTheUpdateStatus() throws InterruptedException {
        Assert.assertTrue(telecallerDispatch.clickUpdateStatus());
        telecallerDispatch.selectStatus("OPEN");
    }

    @And("User click on Print from Select DropDown")
    public void userClickOnPrintFromSelectDropDown() {
        Assert.assertTrue(telecallerDispatch.printInvoice());
    }

    @Then("User verifies the sales invoice")
    public void userVerifiesTheSalesInvoice() {
        Assert.assertTrue(telecallerDispatch.verifySalesInvoice());
    }

    @Then("User Updates Delivery status to Close")
    public void userUpdatesDeliveryStatusToClose() throws InterruptedException {
        Assert.assertTrue(telecallerDispatch.clickUpdateStatus());
        telecallerDispatch.selectStatus("CLOSE");
    }
}