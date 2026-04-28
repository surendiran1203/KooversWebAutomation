package api.POJO.CreateCreditNote;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@JsonIgnoreProperties
public class PosInvoiceItem {
    public String materialCategoryId;
    public String materialCategoryName;
    public String matId;
    public String kpartNum;
    public int itemQty;
    public String unitPrice;
    public String totalPrice;
    public String itemSubTotalPrice;
    public String matName;
    public int finalOrderQty;
    public String orderItemStatus;
    public double discountAmt;
    public String discount;
    public String matCode;
    public String tax1Id;
    public double tax1Amt;
    public String tax1Name;
    public String tax1Pctg;
    public String tax2Id;
    public double tax2Amt;
    public String tax2Name;
    public String tax2Pctg;
    public String maxRetailPrice;
    public String purchaseDiscount;
    public Object margin;
    public String createdBy;
    public String updatedBy;
    public String invoiceType;
    public String priceCalc;
    public String vehMake;
    public Object vehModel;
    public String prdBrand;
    public String hsnCode;
    public String isGst;
    public Object assignedToId;
    public Object assignedToName;
    public Object vehicleVariant;
    public Object vehicleDetails;
    public Object fuelType;
    public Object vehicleId;
    public Object matGenericId;
    public String materialType;
    public String orderEnqNum;
    public Object vendorId;
    public Object vendorName;
    public String isOffers;
    public Object isMatPackage;
    public String orderItemId;
    public String materialUOM;
    public Object orgMaxRetailPrice;
    public Object quantityPerUom;
    public Object regionCode;
    public String customerCode;
    public String invoiceDt;
    public String isFullInvoiced;
    public Object miscAmount;
    public int creditNoteQty;
    public Object isAdditionalCharge;
    public int maxDiscount;
    public String customerName;
    public String customerId;
    public String customerCategoryName;
    public Object customerKCategory;
    public String costPrice;
    public String totalCostPrice;
    public Object promoCode;
    public String promoDiscountAmount;
    public String refInvoiceId;
    public String refInvoiceNum;
    public String refInvoiceDt;
    public String cnRefInvoiceItemId;
    public String companyBranchId;
    public String vehSegment;
    public String parentCompanyBranchId;
    public String turnOverDiscount;
    public String cashDiscount;
    public String materialSubCategoryId;
    public String materialSubCategoryName;
    public String stockEntryId;
    public String orderNum;
    public String orderId;
    public String isItemStatusChangedFromReturn;
}
