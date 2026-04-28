package hooks;

import api.DataProvider;
import api.applicationApi.InvoiceApi;
import context.ScenarioContext;
import context.TestContext;
import dbhelper.DbExecutor;
import factory.DriverFactory;
import io.cucumber.java.*;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import pages.Customer.CustomerPage;
import pages.Customer.SearchByCodePage;
import pages.CustomerVendordiscount.CustomerPricelist.CustomerPriceListPage;
import pages.CustomerVendordiscount.VendorPricelist.VendorPriceListPage;
import pages.Dashboard.HomePage;
import pages.DeliveryChallan.DeliveryChallanPage;
import pages.GSTFilingUpdate.GSTFilingUpdatePage;
import pages.Invoice.*;
import pages.Login.LoginPage;
import pages.Masters.*;
import pages.Material_Dispatch.*;
import pages.Materialmanagement.*;
import pages.MyAccount.AccountPage;
import pages.PartsOrder.*;
import pages.Purchase.GRNPage;
import pages.Purchase.NewDebitPage;
import pages.Purchase.PurchasePage;
import pages.PurchaseOrder.PolistManagerPage;
import pages.PurchaseOrder.PurchaseOrderUploadPage;
import pages.PurchaseOrder.VendorStockUploadPage;
import utilities.ConfigLoader;
import utilities.CredsLoader;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.net.MalformedURLException;
import java.sql.DriverManager;
import java.util.HashMap;
import java.util.Map;

import static dbhelper.DbConfig.closeDriver;
import static dbhelper.DbConfig.initilizeDb;

public class Hooks {
    private final DriverFactory driverFactory = new DriverFactory();
    private WebDriver driver;
    private final TestContext context;

    public Hooks(TestContext context) {

        this.context = context;
    }

    @Before
    public void setUp(Scenario scenario) throws MalformedURLException {
        driver = new DriverFactory().initializeDriver();

        context.driver = driver;
        context.credsLoader = new CredsLoader();
        context.configLoader = new ConfigLoader();
        context.scenario = scenario;
        context.loginPage = new LoginPage(context.driver);
        context.customerPage = new CustomerPage(context.driver);
        context.homepage = new HomePage(context.driver);
        context.accountpage = new AccountPage(context.driver);
        context.scenario = scenario;
        context.searchByCodePage = new SearchByCodePage(context.driver);
        context.bulkUploadPage = new BulkUploadPage(context.driver);
        context.orderSearchPage = new OrderSearchPage(context.driver);
        context.createOrderpage = new CreateOrderPage(context.driver);
        context.estimateEnquiryDetailsPage = new EstimateEnquiryDetailsPage(context.driver);
        context.estimateEnquirySearchPage = new EstimateEnquirySearchPage(context.driver);
        context.vendorPriceListPage = new VendorPriceListPage(context.driver);
        context.customerPriceListPage = new CustomerPriceListPage(context.driver);
        context.createVendorPage = new CreateVendorPage(context.driver);
        context.cgst = new CGST_SGST(context.driver);
        context.igstPage = new IGSTPage(context.driver);
        context.consolidatedInvoice = new ConsolidatedInvoice(context.driver);
        context.insuranceInvoicepage = new InsuranceInvoicepage(context.driver);
        context.proformaInvoicePage = new ProformaInvoicePage(context.driver);
        context.dispatchDetailspage = new DispatchDetailspage(context.driver);
        context.ninetyMinDispatch = new NinetyMinDispatch(context.driver);
        context.creditNotePage = new CreditNotePage(context.driver);
        context.consolidatedCreditNotePage = new ConsolidatedCreditNotePage(context.driver);
        context.invoiceReturnPage = new InvoiceReturnPage(context.driver);
        context.dbExecutor = new DbExecutor();
        context.dataProvider = new DataProvider();
        context.stockEntryPage = new StockEntryPage(context.driver);
        context.intraBranchStockEntryDCPage = new IntraBranchStockEntryDCPage(context.driver);
        context.intraBranchStockEntryPage = new IntraBranchStockEntryPage(context.driver);
        context.damagedStockPage = new DamagedStockPage(context.driver);
        context.rackStockTransferPage = new RackStockTransferPage(context.driver);
        context.deliveryChallanPage = new DeliveryChallanPage(context.driver);
        context.polistManagerPage = new PolistManagerPage(context.driver);
        context.purchaseOrderUploadPage = new PurchaseOrderUploadPage(context.driver);
        context.vendorStockUploadPage = new VendorStockUploadPage(context.driver);
        context.purchasepage = new PurchasePage(context.driver);
        context.newDebitPage = new NewDebitPage(context.driver);
        context.grnPage = new GRNPage(context.driver);
        context.ProductStockItemPage = new ProductStockItemPage(context.driver);
        context.VendorPage = new VendorPage(context.driver);
        context.OfferPackageInquiryPage = new OfferPackageInquiryPage(context.driver);
        context.GenericMasterInquiryPage = new GenericMasterInquiryPage(context.driver);
        context.bulkOrderPage = new BulkOrderPage(context.driver);
        context.stockEntryModificationPage = new StockEntryModificationPage(context.driver);
        context.FreeFlowSearchPage = new FreeFlowSearchPage(context.driver);
        context.invoiceSalesAnalystPage = new InvoiceSalesAnalystPage(context.driver);
        context.telecallerDispatch = new TelecallerDispatch(context.driver);
        context.scenarioContext = new ScenarioContext();
        context.gstfilingupdatePage = new GSTFilingUpdatePage(context.driver);
    }

    @After
    public void tearDown(Scenario scenario) throws IOException {

        if (scenario.isFailed()) {
            try (FileWriter fw = new FileWriter("target/FailedScenarios.txt", true);
                    BufferedWriter bw = new BufferedWriter(fw)) {
                bw.write(scenario.getUri() + ":" + scenario.getLine());
                bw.newLine();
                File sourcePath = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
                byte[] fileContent = FileUtils.readFileToByteArray(sourcePath);
                scenario.attach(fileContent, "image/png", "image");
            }

        }
        driverFactory.closeWebDriver();
        driver.quit();
    }

    @BeforeAll
    public static void before_all() throws IOException {

        initilizeDb();
        Map<String, String> creditLockData = new InvoiceApi().createCustomerWithCreditLock();

        Map<String, String> noCreditLock = new InvoiceApi().createCustomerNoCreditLock();
        Map<String, String> data = new HashMap<>();
       data.putAll(creditLockData);
        data.putAll(noCreditLock);
       new DataProvider().updateCustomerData(data);
    }

    @AfterAll

    public static void after_all() {
        new DriverFactory().closeWebDriver();
    }

}
