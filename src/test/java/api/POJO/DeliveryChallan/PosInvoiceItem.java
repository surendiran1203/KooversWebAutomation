package api.POJO.DeliveryChallan;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.util.ArrayList;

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
    @JsonProperty("unitPrice")
    public String unitPrice;
    public String totalPrice;
    public String itemSubTotalPrice;
    public String matName;
    public int finalOrderQty;
    public String itemStatus;
    public String orderItemId;
    public String orderNum;
    public String orderId;
    public String orderItemStatus;
    public int discountAmt;
    public int discount;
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
    public String companyBranchId;
    public String createdBy;
    public String updatedBy;
    public String parentCompanyBranchId;
    public String invoiceType;
    public String priceCalc;
    public String vehMake;
    public Object vehModel;
    public String prdBrand;
    public String hsnCode;
    public String isGst;
    public String assignedToId;
    public String assignedToName;
    public Object vehicleVariant;
    public Object vehicleDetails;
    public Object fuelType;
    public Object vehicleId;
    public String matGenericId;
    public String materialType;
    public String orderEnqNum;
    public Object vendorId;
    public Object vendorName;
    public String isOffers;
    public String vinNum;
    public Object materialPackageId;
    public Object isMatPackage;
    public String materialUOM;
    public Object quantityPerUom;
    public String regionCode;
    public String customerCode;
    public String invoiceDt;
    public String isFullInvoiced;
    public String customerKCategory;
    public String customerCategoryName;
    public int miscAmount;
    public int maxDiscount;
    public String customerName;
    public String customerId;
    public String costPrice;
    public String totalCostPrice;
    public ArrayList<MatStockIssueList> matStockIssueList;
    public String vehSegment;
    public Object promoCode;
    public Object promoDiscountPercent;
    public String promoDiscountAmount;
    public String turnOverDiscount;
    public String cashDiscount;
    @JsonIgnore
    public String filingStatus;
    public String materialSubCategoryId;
    public String materialSubCategoryName;
}
