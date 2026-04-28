package api.POJO.GRNCreation;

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
    public int discount;
    public int gstBenefit;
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
    public String warehouseId;
    public String createdBy;
    public String updatedBy;
    public String isManageInventory;
    public int maxRetailPrice;
    public String prdBrand;
    public String poId;
    public String poNum;
    public String rackNumber;
    public String goodsReceivedDt;
    public String grnDt;
    public String batchNumber;
    public String grnNumber;
    public String materialType;
    public Object materialUOM;
    public String vendorName;
    public String vendorId;
    public String vendorCode;
    public String isActive;
    public String invoiceType;
    public String invoiceNum;
    public String materialCategoryName;
    public String materialSubCategoryId;
    public String materialSubCategoryName;
    public String parentCompanyBranchId;
    public String stockEntryRefId;
}
