package api;

import api.POJO.*;
import api.POJO.AddInventory.AddInventory;
import api.POJO.AddStockDiffCB.AddStockDiffC;
import api.POJO.Addstockpojo.AddStock;
import api.POJO.CreateCreditNote.CreateCreditNote;
import api.POJO.CreateCustomer_CreditLock.Customer;
import api.POJO.CreateInvoiceKVCustomer.CreateInvoiceKvCustomers;
import api.POJO.CreateVendorInvoiceDiffCB.CreateVendorInvoiceCB;
import api.POJO.CreationVendor.VendorData;
import api.POJO.CreditNote.CreateInvoiceForCreditNote;
import api.POJO.CreteCustomer.CreateCustomer;
import api.POJO.DebitNote.CreateDebitNote;
import api.POJO.DeliveryChallan.DeliveryChallans;
import api.POJO.GRNCreation.*;
import api.POJO.InsuranceSalesOrder.CreateInsuranceSalesOrder;
import api.POJO.Insurance_Invoice.CreateInsuranceOrder;
import api.POJO.Invoice.AddCustomerPriceList;
import api.POJO.Invoice.CreateInvoice;
import api.POJO.MaterialManagement.AddStockEntryByPartCode;
import api.POJO.NinetyMinDelivery.NinetyMinDeliveryPOJO;
import api.POJO.PartsNewOrder.CreatePartsNewOrder;
import api.POJO.PartsOder.CreatePosOrder;
import api.POJO.PartsOrderTwoLineitems.CreatePosTwoLineitemOrder;
import api.POJO.PosInvoiceCreateOrder.CreateInvoiceOrder;
import api.POJO.PosInvoiceItem.PosInvoiceItems;
import api.POJO.PurchaseOrder_Invoice.PurchaseOrderStockEntry;
import api.POJO.PurchasePojo.CreatePurchaseorder;
import api.POJO.ReturnApproveDiffCB.ReturnApproveVendor;
import api.POJO.UpdatePartsOrder.UpdatePartOrder;
import api.POJO.VendorReturnApproval.VendorReturnApproval;
import api.POJO.Vendorinvoice.CreateVendorinvoice;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Map;

public class DataProvider {

    private ObjectMapper mapper = new ObjectMapper();

    public Object getData(String data) {
        Object object = new Object();
        try {
            switch (data) {

                case "CREATE_PARTSORDER":
                    object = mapper.readValue(new File(System.getProperty("user.dir") + File.separator + "src"
                            + File.separator + "test" + File.separator + "resources" + File.separator + "JsonData"
                            + File.separator + "PartsOrder.json"), CreatePosOrder.class);
                    break;
                case "CREATE_PO_ORDER":
                    object = mapper
                            .readValue(
                                    new File(System.getProperty("user.dir") + File.separator + "src" + File.separator
                                            + "test" + File.separator + "resources" + File.separator + "JsonData"
                                            + File.separator + "CreatePurahaseOrder_Toyota.json"),
                                    CreatePurchaseorder.class);
                    break;

                case "CREATE_PARTS_ORDER_TOYOTA_ENGIN_OIL_FOR_PO_ORDER":
                    object = mapper.readValue(new File(System.getProperty("user.dir") + File.separator + "src"
                            + File.separator + "test" + File.separator + "resources" + File.separator + "JsonData"
                            + File.separator + "PartsOrder.json"), CreatePosOrder.class);
                    break;

                case "PO_ORDER_STOCK_ENTRY":
                    object = mapper
                            .readValue(
                                    new File(System.getProperty("user.dir") + File.separator + "src" + File.separator
                                            + "test" + File.separator + "resources" + File.separator + "JsonData"
                                            + File.separator + "PurchaseOrderStockEntry.json"),
                                    PurchaseOrderStockEntry[].class);
                    break;

                case "RETURN_ORDER_ITEM":
                    object = mapper.readValue(new File(System.getProperty("user.dir") + File.separator + "src"
                            + File.separator + "test" + File.separator + "resources" + File.separator + "JsonData"
                            + File.separator + "ReturnOrderItem.json"), ReturnOrderItem.class);
                    break;

                case "CREATE_PARTSORDER_TWOITEMS":
                    object = mapper
                            .readValue(
                                    new File(System.getProperty("user.dir") + File.separator + "src" + File.separator
                                            + "test" + File.separator + "resources" + File.separator + "JsonData"
                                            + File.separator + "PartsTwoLineItemsOrder.json"),
                                    CreatePosTwoLineitemOrder.class);
                    break;
//
//                case "CREATE_PARTSORDER_BY_VEHICLE":
//                    object = mapper.readValue(
//                            new File(System.getProperty("user.dir") + File.separator+"src"+File.separator+"test"+File.separator+"resources"+File.separator+"JsonData"+File.separator+"PartsOrderByVehicle.json"),
//                            CreatePosByVehicle.class);
//                    break;
//
//                case "CREATE_PARTSORDER_BY_PARTNUMBER":
//                    object = mapper.readValue(
//                            new File(System.getProperty("user.dir") + File.separator+"src"+File.separator+"test"+File.separator+"resources"+File.separator+"JsonData"+File.separator+"PartsOrderByPartNumber.json"),
//                            CreateOrderByPartNumber.class);
//                    break;
//
                case "CREATE_INSURANCE_SALESORDER":
                    object = mapper.readValue(new File(System.getProperty("user.dir") + File.separator + "src"
                            + File.separator + "test" + File.separator + "resources" + File.separator + "JsonData"
                            + File.separator + "InsuranceOrder.json"), CreateInsuranceSalesOrder.class);
                    break;

                case "CREATE_INVOICE_WITH_CREDIT_LOCK":
                    object = mapper.readValue(new File(System.getProperty("user.dir") + File.separator + "src"
                            + File.separator + "test" + File.separator + "resources" + File.separator + "JsonData"
                            + File.separator + "InvoiceWithCreditLock.json"), CreateInvoice.class);
                    break;

                case "CREATE_ESTIMATE_ORDER":
                    object = mapper
                            .readValue(
                                    new File(System.getProperty("user.dir") + File.separator + "src" + File.separator
                                            + "test" + File.separator + "resources" + File.separator + "JsonData"
                                            + File.separator + "CreateEstimateOrder.json"),
                                    CreateInsuranceSalesOrder.class);
                    break;

                case "ADD_CUSTOMER_PRICE_LIST":
                    object = mapper
                            .readValue(
                                    new File(System.getProperty("user.dir") + File.separator + "src" + File.separator
                                            + "test" + File.separator + "resources" + File.separator + "JsonData"
                                            + File.separator + "CreateCustomerPriceList_TOD.json"),
                                    AddCustomerPriceList[].class);
                    break;
                case "CREATE_INVOICE":
                    object = mapper.readValue(new File(System.getProperty("user.dir") + File.separator + "src"
                            + File.separator + "test" + File.separator + "resources" + File.separator + "JsonData"
                            + File.separator + "CreditLockInvoice.json"), CreateInvoice.class);
                    break;

                case "CREATE_INVOICE_ORDER":
                    object = mapper.readValue(new File(System.getProperty("user.dir") + File.separator + "src"
                            + File.separator + "test" + File.separator + "resources" + File.separator + "JsonData"
                            + File.separator + "PosInvoiceCreateOrder.json"), CreateInvoiceOrder.class);
                    break;

                case "CREATE_INVOICE_CREDITNOTE":
                    object = mapper.readValue(new File(System.getProperty("user.dir") + File.separator + "src"
                            + File.separator + "test" + File.separator + "resources" + File.separator + "JsonData"
                            + File.separator + "CreateInvoice_CreditNote.json"), CreateInvoiceForCreditNote.class);
                    break;

                case "CREATE_VENDOR":
                    object = mapper.readValue(new File(System.getProperty("user.dir") + File.separator + "src"
                            + File.separator + "test" + File.separator + "resources" + File.separator + "JsonData"
                            + File.separator + "VendorCreation.json"), VendorData.class);
                    break;

                case "CREATE_CUSTOMER":
                    object = mapper.readValue(new File(System.getProperty("user.dir") + File.separator + "src"
                            + File.separator + "test" + File.separator + "resources" + File.separator + "JsonData"
                            + File.separator + "Customer.json"), CreateCustomer.class);
                    break;
                case "CREATE_NO_CREDIT_LOCK_ORDER":
                    object = mapper
                            .readValue(
                                    new File(System.getProperty("user.dir") + File.separator + "src" + File.separator
                                            + "test" + File.separator + "resources" + File.separator + "JsonData"
                                            + File.separator + "CreateNoCreditLockOrder.json"),
                                    CreatePartsNewOrder.class);
                    break;

                case "CREATE_HEAD_LIGHT_PART_ORDER":
                    object = mapper
                            .readValue(
                                    new File(System.getProperty("user.dir") + File.separator + "src" + File.separator
                                            + "test" + File.separator + "resources" + File.separator + "JsonData"
                                            + File.separator + "CreateHeadLightPartOrder.json"),
                                    CreatePartsNewOrder.class);
                    break;

                case "CREATE_PARTS_ORDER_BS6_ENGIN_OIL":
                    object = mapper
                            .readValue(
                                    new File(System.getProperty("user.dir") + File.separator + "src" + File.separator
                                            + "test" + File.separator + "resources" + File.separator + "JsonData"
                                            + File.separator + "CreatePartsOrder_BS6_EnginOil.json"),
                                    CreatePartsNewOrder.class);
                    break;

                case "CREATE_INSURANCE_ORDER":
                    object = mapper
                            .readValue(
                                    new File(System.getProperty("user.dir") + File.separator + "src" + File.separator
                                            + "test" + File.separator + "resources" + File.separator + "JsonData"
                                            + File.separator + "ConfirmInsuranceOrder.json"),
                                    CreateInsuranceOrder.class);
                    break;

                case "CONFIRM_ESTIMATE_ORDER":
                    object = mapper
                            .readValue(
                                    new File(System.getProperty("user.dir") + File.separator + "src" + File.separator
                                            + "test" + File.separator + "resources" + File.separator + "JsonData"
                                            + File.separator + "ConfirmEstimateOrder.json"),
                                    CreateInsuranceOrder.class);
                    break;

                case "UPDATE_CONFIRM_ORDER":
                    object = mapper.readValue(new File(System.getProperty("user.dir") + File.separator + "src"
                            + File.separator + "test" + File.separator + "resources" + File.separator + "JsonData"
                            + File.separator + "UpdateConfirmOrder.json"), UpdatePartOrder.class);
                    break;

                case "CREATE_PARTS_ORDER":
                    object = mapper.readValue(new File(System.getProperty("user.dir") + File.separator + "src"
                            + File.separator + "test" + File.separator + "resources" + File.separator + "JsonData"
                            + File.separator + "Createorder.json"), CreatePartsNewOrder.class);
                    break;

                case "MARGIN_LOCK":
                    object = mapper.readValue(new File(System.getProperty("user.dir") + File.separator + "src"
                            + File.separator + "test" + File.separator + "resources" + File.separator + "JsonData"
                            + File.separator + "MarginLockOrderData.json"), CreatePartsNewOrder.class);
                    break;

                case "NINETY_MIN_DELIVERY":
                    object = mapper.readValue(new File(System.getProperty("user.dir") + File.separator + "src"
                            + File.separator + "test" + File.separator + "resources" + File.separator + "JsonData"
                            + File.separator + "nintyMinDelivery.json"), NinetyMinDeliveryPOJO.class);
                    break;

                case "NO_CREDIT_LOCK":
                    object = mapper.readValue(
                            new File(System.getProperty("user.dir") + File.separator + "src" + File.separator + "test"
                                    + File.separator + "resources" + File.separator + "JsonData" + File.separator
                                    + "CreateNoCreditLockOilFilterOrder.json"),

                            CreatePartsNewOrder.class);
                    break;

                case "IGST_ORDER":
                    object = mapper.readValue(new File(System.getProperty("user.dir") + File.separator + "src"
                            + File.separator + "test" + File.separator + "resources" + File.separator + "JsonData"
                            + File.separator + "IgstMaterialInventory.json"), AddInventory[].class);
                    break;

                case "INSURANCE_ORDER":
                    object = mapper.readValue(new File(System.getProperty("user.dir") + File.separator + "src"
                            + File.separator + "test" + File.separator + "resources" + File.separator + "JsonData"
                            + File.separator + "InsuranceOrder.json"), Orders.class);
                    break;

                case "INVOICE":
                    object = mapper.readValue(new File(System.getProperty("user.dir") + File.separator + "src"
                            + File.separator + "test" + File.separator + "resources" + File.separator + "JsonData"
                            + File.separator + "CreateInvoice.json"), CreateInvoice.class);
                    break;

                case "CREDIT_LOCK_INVOICE":
                    object = mapper.readValue(new File(System.getProperty("user.dir") + File.separator + "src"
                            + File.separator + "test" + File.separator + "resources" + File.separator + "JsonData"
                            + File.separator + "CrediLockInvoice.json"), CreateInvoice.class);
                    break;

                case "RETURN_ORDER":
                    object = mapper.readValue(new File(System.getProperty("user.dir") + File.separator + "src"
                            + File.separator + "test" + File.separator + "resources" + File.separator + "JsonData"
                            + File.separator + "ReturnOrder.json"), ReturnOrder[].class);
                    break;

                case "APPROVE_RETURN":
                    object = mapper.readValue(new File(System.getProperty("user.dir") + File.separator + "src"
                            + File.separator + "test" + File.separator + "resources" + File.separator + "JsonData"
                            + File.separator + "Approvereturn.json"), ApproveReturn[].class);
                    break;

                case "APPROVE_RETURN_KTEST":
                    object = mapper.readValue(new File(System.getProperty("user.dir") + File.separator + "src"
                            + File.separator + "test" + File.separator + "resources" + File.separator + "JsonData"
                            + File.separator + "Approvereturn_test.json"), ApproveReturn[].class);
                    break;

                case "ADD_IGST_INVENTORY":
                    object = mapper
                            .readValue(
                                    new File(System.getProperty("user.dir") + File.separator + "src" + File.separator
                                            + "test" + File.separator + "resources" + File.separator + "JsonData"
                                            + File.separator + "AddOilFilter_Inventory.json"),
                                    AddIGST_Inventory[].class);
                    break;

                case "ADD_HEAD_LIGHT_KIT":
                    object = mapper.readValue(new File(System.getProperty("user.dir") + File.separator + "src"
                            + File.separator + "test" + File.separator + "resources" + File.separator + "JsonData"
                            + File.separator + "Add_HeadLigh_Kit.json"), AddInventory[].class);
                    break;

                case "ADD_ENGIN_OIL_20W50":
                    object = mapper.readValue(new File(System.getProperty("user.dir") + File.separator + "src"
                            + File.separator + "test" + File.separator + "resources" + File.separator + "JsonData"
                            + File.separator + "Add_EnginOil_20W50.json"), AddInventory[].class);
                    break;

                case "ADD_GEAR_OIL_IGST_INVENTORY":
                    object = mapper.readValue(new File(System.getProperty("user.dir") + File.separator + "src"
                            + File.separator + "test" + File.separator + "resources" + File.separator + "JsonData"
                            + File.separator + "AddGearOil_Inventory.json"), AddIGST_Inventory[].class);
                    break;

                case "ADD_BS6_ENGINOIL":
                    object = mapper.readValue(new File(System.getProperty("user.dir") + File.separator + "src"
                            + File.separator + "test" + File.separator + "resources" + File.separator + "JsonData"
                            + File.separator + "AddBS6_EnginOil.json"), AddIGST_Inventory[].class);
                    break;

                case "ADD_SWITCH_MARGINLOCK_IGST":
                    object = mapper
                            .readValue(
                                    new File(System.getProperty("user.dir") + File.separator + "src" + File.separator
                                            + "test" + File.separator + "resources" + File.separator + "JsonData"
                                            + File.separator + "Add_Switch_MarginLock_IGST.json"),
                                    AddIGST_Inventory[].class);
                    break;

                case "ADD_SWITCH_MARGINLOCK_CGST":
                    object = mapper
                            .readValue(
                                    new File(System.getProperty("user.dir") + File.separator + "src" + File.separator
                                            + "test" + File.separator + "resources" + File.separator + "JsonData"
                                            + File.separator + "Add_Switch_MarginLock_CGST.json"),
                                    AddIGST_Inventory[].class);
                    break;

                case "CREATE_GEAR_OIL_IGST_INVENTORY":
                    object = mapper.readValue(new File(System.getProperty("user.dir") + File.separator + "src"
                            + File.separator + "test" + File.separator + "resources" + File.separator + "JsonData"
                            + File.separator + "CreateGearOilOrder.json"), CreatePartsNewOrder.class);
                    break;

                case "INSURANCE_ORDER_INVENTORY":
                    object = mapper.readValue(new File(System.getProperty("user.dir") + File.separator + "src"
                            + File.separator + "test" + File.separator + "resources" + File.separator + "JsonData"
                            + File.separator + "AddBreakPad_Inventory.json"), AddInventory[].class);
                    break;

                case "CREATE_CUSTOMER_CREDITLOCK":
                    object = mapper.readValue(new File(System.getProperty("user.dir") + File.separator + "src"
                            + File.separator + "test" + File.separator + "resources" + File.separator + "JsonData"
                            + File.separator + "CreateCustomer_CrediLock.json"), Customer.class);
                    break;

                case "CREATE_CUSTOMER_NO_CREDITLOCK":
                    object = mapper.readValue(new File(System.getProperty("user.dir") + File.separator + "src"
                            + File.separator + "test" + File.separator + "resources" + File.separator + "JsonData"
                            + File.separator + "CreateCustomer_NoCreditLock.json"), Customer.class);
                    break;
                case "ADD_DELIVERY_CHALLAN":
                    object = mapper.readValue(new File(System.getProperty("user.dir") + File.separator + "src"
                            + File.separator + "test" + File.separator + "resources" + File.separator + "JsonData"
                            + File.separator + "DeliveryChallan.json"), DeliveryChallans.class);
                    break;

                case "CREATE_STOCKENTRYBYPARTCODE":
                    object = mapper
                            .readValue(
                                    new File(System.getProperty("user.dir") + File.separator + "src" + File.separator
                                            + "test" + File.separator + "resources" + File.separator + "JsonData"
                                            + File.separator + "StockEntryByPartCode.json"),
                                    AddStockEntryByPartCode[].class);

                    break;

                case "ADD_INVENTORY":
                    object = mapper.readValue(new File(System.getProperty("user.dir") + File.separator + "src"
                            + File.separator + "test" + File.separator + "resources" + File.separator + "JsonData"
                            + File.separator + "AddMaterialInventory.json"), AddInventory[].class);
                    break;

                case "ADD_CGSTSGST_INVOICE":
                    object = mapper.readValue(new File(System.getProperty("user.dir") + File.separator + "src"
                            + File.separator + "test" + File.separator + "resources" + File.separator + "JsonData"
                            + File.separator + "PosInvoiceItems.json"), PosInvoiceItems.class);
                    break;

                case "IGST_NO_CREDIT_LOCK_CUSTOMER":
                    object = mapper.readValue(new File(System.getProperty("user.dir") + File.separator + "src"
                            + File.separator + "test" + File.separator + "resources" + File.separator + "JsonData"
                            + File.separator + "Igst_No_Credt_Lock_Customer.json"), Customer.class);
                    break;

                case "CGST_KOOVERS_BRANCH_NO_CREDIT_LOCK_CUSTOMER":
                    object = mapper
                            .readValue(
                                    new File(System.getProperty("user.dir") + File.separator + "src" + File.separator
                                            + "test" + File.separator + "resources" + File.separator + "JsonData"
                                            + File.separator + "CreateKooversBranchCustomer_CGST.json"),
                                    Customer.class);
                    break;

                case "IGST_KOOVERS_BRANCH_NO_CREDIT_LOCK_CUSTOMER":
                    object = mapper.readValue(new File(System.getProperty("user.dir") + File.separator + "src"
                            + File.separator + "test" + File.separator + "resources" + File.separator + "JsonData"
                            + File.separator + "CreateCustomerKooverBranch_IGST.json"), Customer.class);
                    break;
                case "IGST_CREDIT_LOCK_CUSTOMER":
                    object = mapper.readValue(new File(System.getProperty("user.dir") + File.separator + "src"
                            + File.separator + "test" + File.separator + "resources" + File.separator + "JsonData"
                            + File.separator + "Igst_Credit_Lock_Customer.json"), Customer.class);
                    break;

                case "CREATE_PURCHASE_ORDER":
                    object = mapper
                            .readValue(
                                    new File(System.getProperty("user.dir") + File.separator + "src" + File.separator
                                            + "test" + File.separator + "resources" + File.separator + "JsonData"
                                            + File.separator + "Purchaseordercreation.json"),
                                    CreatePurchaseorder.class);
                    break;

                case "CREATE_ADD_STOCK":
                    object = mapper.readValue(new File(System.getProperty("user.dir") + File.separator + "src"
                            + File.separator + "test" + File.separator + "resources" + File.separator + "JsonData"
                            + File.separator + "addstock.json"), AddStock[].class);
                    break;
                case "CREATE_VENDOR_INVOICE":
                    object = mapper
                            .readValue(
                                    new File(System.getProperty("user.dir") + File.separator + "src" + File.separator
                                            + "test" + File.separator + "resources" + File.separator + "JsonData"
                                            + File.separator + "Vendorinvoicecreation.json"),
                                    CreateVendorinvoice.class);
                    break;
                case "VENDOR_RETURN_APPROVAL":
                    object = mapper.readValue(new File(System.getProperty("user.dir") + File.separator + "src"
                            + File.separator + "test" + File.separator + "resources" + File.separator + "JsonData"
                            + File.separator + "returnapproval.json"), VendorReturnApproval[].class);
                    break;
                // PurchaseOrderDiffCB.json
                case "DIFF_COMPANY_BRANCH":
                    object = mapper.readValue(new File(System.getProperty("user.dir") + File.separator + "src"
                            + File.separator + "test" + File.separator + "resources" + File.separator + "JsonData"
                            + File.separator + "PurchaseOrderDiffCB.json"), CreatePurchaseorder.class);
                    break;
                case "ADD_STOCK_DIFF_CB":
                    object = mapper.readValue(new File(System.getProperty("user.dir") + File.separator + "src"
                            + File.separator + "test" + File.separator + "resources" + File.separator + "JsonData"
                            + File.separator + "AddStockDiffCB.json"), AddStockDiffC[].class);
                    break;
                case "CREATE_VENDOR_INVOCIE_DIFF_CB":
                    object = mapper
                            .readValue(
                                    new File(System.getProperty("user.dir") + File.separator + "src" + File.separator
                                            + "test" + File.separator + "resources" + File.separator + "JsonData"
                                            + File.separator + "VendorInvoiceCreationDiffCB.json"),
                                    CreateVendorInvoiceCB.class);
                    break;
                case "RETURN_APPROVE_DIFF_CB":
                    object = mapper
                            .readValue(
                                    new File(System.getProperty("user.dir") + File.separator + "src" + File.separator
                                            + "test" + File.separator + "resources" + File.separator + "JsonData"
                                            + File.separator + "ReturnApprovalForDiffCB.json"),
                                    ReturnApproveVendor[].class);
                    break;

                case "CREATE_DEBIT_NOTE":
                    object = mapper.readValue(new File(System.getProperty("user.dir") + File.separator + "src"
                            + File.separator + "test" + File.separator + "resources" + File.separator + "JsonData"
                            + File.separator + "CreateDebitNote.json"), CreateDebitNote.class);
                    break;
                case "CREATE_CREDIT_NOTE":
                    object = mapper.readValue(new File(System.getProperty("user.dir") + File.separator + "src"
                            + File.separator + "test" + File.separator + "resources" + File.separator + "JsonData"
                            + File.separator + "CreateCreditNote.json"), CreateCreditNote.class);
                    break;

                case "GRNNUMBER_CREATION":
                    object = mapper.readValue(new File(System.getProperty("user.dir") + File.separator + "src"
                            + File.separator + "test" + File.separator + "resources" + File.separator + "JsonData"
                            + File.separator + "POlistManager_GRNCreation.json"), GRNCreation[].class);
                    break;
                case "CREATE_INVOICE_ORDER_KV_CUSTOMER":
                    object = mapper.readValue(new File(System.getProperty("user.dir") + File.separator + "src"
                            + File.separator + "test" + File.separator + "resources" + File.separator + "JsonData"
                            + File.separator + "CreateOrderKvCust1.json"), CreateInvoiceOrder.class);
                    break;

                case "GRNPURCHASE_ORDER":
                    object = mapper
                            .readValue(
                                    new File(System.getProperty("user.dir") + File.separator + "src" + File.separator
                                            + "test" + File.separator + "resources" + File.separator + "JsonData"
                                            + File.separator + "GRNCreationPurchaseOrder.json"),
                                    GRNPurchaseOrderCreation.class);

                    break;
                case "CREATE_VENDOR_INVOICE_FOR_GRN":
                    object = mapper
                            .readValue(
                                    new File(System.getProperty("user.dir") + File.separator + "src" + File.separator
                                            + "test" + File.separator + "resources" + File.separator + "JsonData"
                                            + File.separator + "GRNvendorInvoiceCreation.json"),
                                    GRNVendorInvoice.class);
                    break;
                case "VENDOR_INVOICE_RETURN_REQUEST":
                    object = mapper.readValue(new File(System.getProperty("user.dir") + File.separator + "src"
                            + File.separator + "test" + File.separator + "resources" + File.separator + "JsonData"
                            + File.separator + "vendorReturnReq.json"), VendorReturnReq[].class);
                    break;
                case "VENDOR_INVOICE_RETURN_APPROVAL":
                    object = mapper
                            .readValue(
                                    new File(System.getProperty("user.dir") + File.separator + "src" + File.separator
                                            + "test" + File.separator + "resources" + File.separator + "JsonData"
                                            + File.separator + "VendorInvoiceReturnApproval.json"),
                                    VendorInvoiceReturnApproval[].class);
                    break;
                case "CREATE_INVOICE_KV_CUSTOMER":
                    object = mapper
                            .readValue(
                                    new File(System.getProperty("user.dir") + File.separator + "src" + File.separator
                                            + "test" + File.separator + "resources" + File.separator + "JsonData"
                                            + File.separator + "CreateInvoiceKVCus.json"),
                                    CreateInvoiceKvCustomers.class);
                    break;
                default:
                    System.out.println("data not found");

            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return object;
    }

    public void updateCustomerData(Map<String, String> customerData) {
        try {
            String userDir = System.getProperty("user.dir");
            String filePath = userDir + File.separator + "src" + File.separator + "test" + File.separator + "resources"
                    + File.separator + "JsonData" + File.separator + "CustomerData.json";

            Map<String, Object> data = mapper.readValue(new File(filePath), Map.class);

            writeJsonToFile(new File(filePath), customerData);
        } catch (Exception e) {

        }
    }

    public void writeJsonToFile(File filePath, Map<String, String> data) throws IOException {

        mapper.writerWithDefaultPrettyPrinter().writeValue(filePath, data);
        System.out.println("Updated data written to " + filePath);
    }

    public static Map<String, Object> readJsonFileAsMap(String filePath) {
        // Create ObjectMapper instance
        ObjectMapper objectMapper = new ObjectMapper();

        try {
            // Read JSON file into a Map
            File jsonFile = new File(filePath);
            if (!jsonFile.exists()) {
                System.out.println("The JSON file does not exist.");
                return null;
            }

            // Read the JSON file and map it to a Map<String, Object>
            return objectMapper.readValue(jsonFile, Map.class);

        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public String getJsonData(String Key) {
        String customerName = null;
        Map<String, Object> jsonData = readJsonFileAsMap(
                System.getProperty("user.dir") + File.separator + "src" + File.separator + "test" + File.separator
                        + "resources" + File.separator + "JsonData" + File.separator + "CustomerData.json");

        // Accessing specific key-value pairs from the Map
        if (jsonData != null) {
            // Example 1: Get the CREDIT_LOCK_CUSTOMER_NAME
            customerName = (String) jsonData.get(Key);
            System.out.println("The Value is : " + customerName);
        }
        return customerName;
    }
}