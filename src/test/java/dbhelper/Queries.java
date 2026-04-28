package dbhelper;

public interface Queries
{
    public static final String orderquery = "select ORDER_NUM,CUSTOMER_ID ,CUSTOMER_NAME, is_active, CUSTOMER_K_CATEGORY from  pos_order ORDER BY CREATED_DT DESC LIMIT 1";
    public static final String orderquery1 = "select ORDER_NUM,CUSTOMER_CODE, is_active,VEHICLE_NUMBER,CUSTOMER_K_CATEGORY from  pos_order_items ORDER BY CREATED_DT DESC LIMIT 1";
    public static final String orderquery2 = "select ORDER_NUM,CUSTOMER_CODE,MAT_CODE, is_active,MAT_NAME,CUSTOMER_K_CATEGORY from  pos_order_items ORDER BY CREATED_DT DESC LIMIT 1";
    public static final String customer_query = "SELECT ID,CUSTOMER_CODE,NAME ,STATUS,K_CATEGORY,CITY,MOBILE_NUM, CUSTOMER_TYPE FROM  btob_customer WHERE NAME='%s'";
    public static final String salesOrderquery = "SELECT CUSTOMER_NAME,SO_NUM FROM  sales_order WHERE customer_name LIKE '%%s%%' ORDER BY CREATED_DT DESC LIMIT 1";
    public static final String invoiceNo = "SELECT INVOICE_NUM FROM  pos_invoice where INVOICE_STATUS=\"OPEN\" order by UPDATED_DT desc limit 1 ;";
    public static final String deliveredInvoiceNo = "SELECT INVOICE_NUM FROM  pos_invoice where INVOICE_STATUS=\"DELIVERED\" order by UPDATED_DT desc limit 1 ;";
    public static final String orderId = "SELECT ID FROM mat_inventory where  ORDER_ID='%s' order by UPDATED_DT desc limit 1;";
    public static final String mat_inventoryID = "select ID from mat_inventory where INVOICE_NUM='%s';";
    public static final String insuranceOrderNumber = "select * from pos_invoice where invoice_type=\"INSURANCE\"  order by UPDATED_DT desc limit 1;";
    public static final String returnOrderInvoice = "SELECT INVOICE_NUM FROM  material_stock_issue where APPROVED_BY_ID!=\"\" and INVOICE_NUM like \"800%\" order by CREATED_DT desc limit 1 ;\n";
    public static final String creditNoteNumber = "SELECT CREDIT_NOTE_NUM FROM  pos_invoice where invoice_type=\"CREDIT_NOTE\" and CREDIT_NOTE_NUM!=\"\"  order by CREATED_DT desc limit 1;\n";
    public static final String irnStatusFailure = "Select INVOICE_NUM from  pos_invoice where IRN_STATUS=\"FAILURE\" order by CREATED_DT desc limit 1;";
    public static final String openStatusFailure = "Select INVOICE_NUM from  pos_invoice where INVOICE_STATUS=\"OPEN\" and IRN_STATUS=\"SUCCESS\"order by CREATED_DT desc limit 1;";
    public static final String ninetyMinInvoice = "SELECT INVOICE_NUM FROM  pos_invoice where KINVOICE_TYPE=\"90 mins\" order by CREATED_DT desc;";
    public static final String ninetyMinCustomerName = "SELECT CUSTOMER_NAME FROM  pos_invoice where KINVOICE_TYPE=\"90 mins\" order by CREATED_DT desc limit 1;";
    public static final String dispatchInvoice = "Select INVOICE_NUM from  pos_invoice where INVOICE_NUM!=\"\" ORDER BY UPDATED_DT desc limit 1;";
    public static final String dispatchCustomerName = "Select CUSTOMER_NAME from  pos_invoice ORDER BY UPDATED_DT desc limit 1;";
    public static final String proformaInvoice = "select INVOICE_NUM,INVOICE_DT from pos_invoice where invoice_type=\"proforma\" ORDER BY UPDATED_DT desc limit 1;";
    public static final String proformaIgstInvoice = "select INVOICE_NUM,INVOICE_DT from pos_invoice where invoice_type=\"proforma_IGST\" ORDER BY UPDATED_DT desc limit 1;";
    public static final String creditNoteNUmberAndDate = "SELECT INVOICE_NUM,INVOICE_DT FROM  pos_invoice where KINVOICE_TYPE = \"CREDITNOTE_MRP\" AND IRN_STATUS=\"FAILURE\" and INVOICE_STATUS=\"OPEN\" ORDER BY UPDATED_DT desc LIMIT 1 ;";
    public static final String invoiceId = "select INVOICE_ID from pos_invoice_items where ORDER_ID = '%s'  order by INVOICE_ID desc limit 1;";
    public static final String verifyStockDeduction = "select ISSUE_WH_ID,ISSUE_WH_NAME from material_stock_issue where INVOICE_NUM = '%s' ;";
    public static final String idAndStockRefID_matStockIssue = "select ID,stock_entry_ref_id from material_stock_issue where INVOICE_ID='%s' and IS_ACTIVE='Y';";
    public static final String idAndStockRefID_matInventory = "select STOCK_ISSUE_ID,stock_entry_ref_id from mat_inventory where INVOICE_NUM='%s';";
    public static final String invoiceItemId = "select ID from pos_invoice_items where ORDER_ID = '%s'  order by INVOICE_ID asc limit 1;";

   }