package api.POJO.DebitNote;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@JsonIgnoreProperties
public class VendorInvoiceItemsList {
    public String materialCategoryId;
    public String matId;
    public int finalOrderQty;
    public String unitPrice;
    public Object orderId;
    public String orderItemId;
    public String matName;
    public String hsnCode;
    public String itemStatus;
    public String discount;
    public String totalPrice;
    public String matTaxAblePrice;
    public String matCode;
    public String tax1Id;
    public String tax1Amt;
    public String tax1Name;
    public String tax2Id;
    public String tax2Amt;
    public String tax2Name;
    public String tax1Percent;
    public String tax2Percent;
    public String companyBranchId;
    public String createdBy;
    public String updatedBy;
    public String isManageInventory;
    public String maxRetailPrice;
    public Object materialUOM;
    public String vendorName;
    public String vendorId;
    public String vendorCode;
    public String isActive;
    public String invoiceType;
    public String prdBrand;
    public Object warehouseId;
    public String materialType;
    public String debitNoteDt;
    public String materialCategoryName;
    public String parentCompanyBranchId;
    public String grnNumber;
    public String materialSubCategoryName;
    public String materialSubCategoryId;
    public Object grnDt;
    public String refInvoiceNum;
    public String refInvoiceId;
    public String refInvoiceDt;
    public String dnRefInvoiceItemId;
    public String vdrInvItemId;
    public String stockIssueId;
}
