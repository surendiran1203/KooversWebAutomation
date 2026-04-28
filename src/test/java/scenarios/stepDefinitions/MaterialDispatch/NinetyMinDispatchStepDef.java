package scenarios.stepDefinitions.MaterialDispatch;

import api.applicationApi.NinetyMinProduct;
import context.ScenarioContext;
import context.TestContext;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.testng.Assert;
import pages.Material_Dispatch.DispatchDetailspage;
import pages.Material_Dispatch.NinetyMinDispatch;
import utilities.ConfigLoader;

public class NinetyMinDispatchStepDef {
    public NinetyMinDispatch ninetyMinDispatch;
    //
    public ConfigLoader configLoader;
    public Scenario scenario;
    public DispatchDetailspage dispatchDetailspage;
    public ScenarioContext scenarioContext;

    public NinetyMinDispatchStepDef(TestContext context) {
        ninetyMinDispatch = context.ninetyMinDispatch;
        this.configLoader = context.configLoader;
        this.scenario = context.scenario;
        this.scenarioContext = context.scenarioContext;
        this.dispatchDetailspage = context.dispatchDetailspage;
    }

    @Then("User click on NinetyMin Dispatch Button")
    public void userClickOnNinetyMinDispacthButton() throws InterruptedException {
        // id = new NinetyMinProduct().getProductId().get("id");
        scenarioContext.setNinetyMinInvoiceNo(new NinetyMinProduct().getProductId().get("id"));
        scenarioContext.setId(new NinetyMinProduct().getProductId().get("id"));
        scenario.log("The Id is " + scenarioContext.getId());
        Thread.sleep(1000);
        Assert.assertTrue(ninetyMinDispatch.verifyNinetyMinButton());

        ninetyMinDispatch.clickNinetyMinButton();
    }

    @And("User click on Dispatch button in NinetyMin")
    public void userClickOnDispatchButtonInNinetyMin() {
        ninetyMinDispatch.clickOpenTypeDispatch();
    }

    @Then("User verifies the result for All Status in ninety minutes dispatch")
    public void userVerifiesTheResultForAllStatusInNinetyMinutesDispatch() {
        scenario.log("Verifying the All Status");
        Assert.assertTrue(ninetyMinDispatch.verifyInvoiceStatusAllSearch());
    }

    @Then("User verifies the result for READY TO DISPATCH Status in ninety minutes dispatch")
    public void userVerifiesTheResultForREADYTODISPATCHStatusInNinetyMinutesDispatch() {
        scenario.log("Verifying the READY TO DISPATCH Status");
        Assert.assertTrue(ninetyMinDispatch.verifyInvoiceStatusReadyToDispatchSearch());
    }

    @Then("User verifies the result for DISPATCH Status in ninety minutes dispatch")
    public void userVerifiesTheResultForDISPATCHStatusInNinetyMinutesDispatch() {
        scenario.log("Verifying the DISPATCH Status");
        Assert.assertTrue(ninetyMinDispatch.verifyInvoiceStatusDispatchSearch());
    }

    @Then("User verifies the result for DELIVERED Status in ninety minutes dispatch")
    public void userVerifiesTheResultForDELIVEREDStatusInNinetyMinutesDispatch() {
        scenario.log("Verifying the DELIVERED Status");
        Assert.assertTrue(ninetyMinDispatch.verifyInvoiceStatusDeliveredSearch());
    }

    @Then("User verifies the result for Cancelled Status in ninety minutes dispatch")
    public void userVerifiesTheResultForCANCELLEDStatusInNinetyMinutesDispatch() {
        scenario.log("Verifying the Cancelled Status");
        Assert.assertTrue(ninetyMinDispatch.verifyInvoiceStatusCancelledSearch());
    }

    @Then("User click on cancel invoice button")
    public void userClickOnCancelInvoiceButton() {
        scenario.log("clicking invoice button");
        Assert.assertTrue(ninetyMinDispatch.cancelInvoice());
    }

    @Then("User verifies the updated reschedule in Ninety min")
    public void userVerifiesTheUpdatedRescheduleInNinetyMin() throws InterruptedException {
        Assert.assertTrue(ninetyMinDispatch.verifyRescheduleDataInNinetyMin("DISPATCHED"));
    }

    @Then("User click on Dispatch button in Ninety min")
    public void userClickOnDispatchButtonInNinetyMinutes() {
        ninetyMinDispatch.clickDispatchButton();
    }

    @Then("User enters the name , Date, Driver number and click on Ok button in Ninety min")
    public void userEntersTheNameDateDriverNumberAndClickOnOkButtonInMinetyMin() throws InterruptedException {
        scenario.log("entering the name ,Date,Driver number and click on OK button");
        ninetyMinDispatch.enterMandatoryFieldsForRescheduleInNinetyMin(
                configLoader.getProperty("MATERIAL_DISPATCH.DRIVER_NAME"),
                configLoader.getProperty("MATERIAL_DISPATCH.DRIVER_NUMBER"), scenarioContext.getId());
    }

    @Then("User verifies the updated reschedule status to open in Ninety min")
    public void userVerifiesTheUpdatedRescheduleStatusToOpenInNinetyMin() throws InterruptedException {
        scenario.log("verifying the updated reschedule status to open in Ninety min");
        Assert.assertTrue(ninetyMinDispatch.verifyRescheduleDataInNinetyMin("OPEN"));
    }

    @Then("User verifies the Error Inquiry")
    public void userVerifiesTheErrorInquiry() {
        scenario.log("verifying the Error Inquiry");
        Assert.assertTrue(ninetyMinDispatch.verifyIRNErrorInquiry());
    }

    @And("User click on E-invoice Drop-Down button and chooses E Invoice Issue Details")
    public void userClickOnEInvoiceDropDownButtonAndChooses() {
        scenario.log("verifying the E Invoice details");
        ninetyMinDispatch.clickEInvoiceIssueDetails();
    }

    @And("User click on E-invoice Drop-Down button and chooses E Invoice Generate")
    public void userClickOnEInvoiceDropDownButtonAndChoosesEInvoiceGenerate() {
        scenario.log("click on E-invoice drop down button and choose the E Invoice Generate");
        Assert.assertTrue(ninetyMinDispatch.clickGenerateEInvoice());
    }

    @Then("User search for open status invoice and click on dispatch button")
    public void userSearchForOpenStatusInvoiceAndClickOnDispatchButton() {
        scenario.log("searching for Invoice " + scenarioContext.getId());
        ninetyMinDispatch.searchInvoice(scenarioContext.getId());
    }

    @Then("User verifies the updated reschedule status to Dispatch in Ninety min")
    public void userVerifiesTheUpdatedRescheduleStatusToDispatchInNinetyMin() {
        scenario.log("verifying the dispatch status " + scenarioContext.getId());
        Assert.assertTrue(ninetyMinDispatch.verifyDispatchedStatus(scenarioContext.getId()));
    }

    @Then("User verifies the updated reschedule status to OPEN in Ninety min")
    public void userVerifiesTheUpdatedRescheduleStatusToOPENInNinetyMin() throws InterruptedException {
        Assert.assertTrue(ninetyMinDispatch.verifyOPENStatus(dispatchDetailspage));
    }

    @Then("User enters the Name , Date, Driver number and click on Ok button for Reschedule Dispatch")
    public void userEntersTheNameDateDriverNumberAndClickOnOkButtonForRescheduleDispatch() throws InterruptedException {
        ninetyMinDispatch.enterMandatoryFieldsForRescheduleDispatchInNinetyMin(
                configLoader.getProperty("MATERIAL_DISPATCH.DRIVER_NAME"),
                configLoader.getProperty("MATERIAL_DISPATCH.DRIVER_NUMBER"), scenarioContext.getId());
    }

    @Then("User enters All the details like Driver name , Date, Driver number and click on Ok button in Ninety min")
    public void userEntersAllTheDeatilsLikeNameDateDriverNumberAndClickOnOkButtonInNinetyMin()
            throws InterruptedException {
        ninetyMinDispatch.enterRescheduleInNinetyMin(configLoader.getProperty("MATERIAL_DISPATCH.DRIVER_NAME"),
                configLoader.getProperty("MATERIAL_DISPATCH.DRIVER_NUMBER"), scenarioContext.getId());
    }

    @Then("User enters All the details including  name , Date, Driver number and click on Ok button for Reschedule Dispatch")
    public void userEntersAllTheDetailsIncludingNameDateDriverNumberAndClickOnOkButtonForRescheduleDispatch()
            throws InterruptedException {
        ninetyMinDispatch.enterRescheduleDispatchInNinetyMin(configLoader.getProperty("MATERIAL_DISPATCH.DRIVER_NAME"),
                configLoader.getProperty("MATERIAL_DISPATCH.DRIVER_NUMBER"), scenarioContext.getId());
    }
}
