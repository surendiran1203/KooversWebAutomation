package api.POJO.NinetyMinDelivery;

import lombok.*;

import java.util.ArrayList;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class PosInvoiceItem {
    public String materialCategoryId;
    public String materialCategoryName;
    public String materialSubCategoryName;
    public String materialSubCategoryId;
    public String kInvoiceType;
    public String matId;
    public Object kpartNum;
    public int itemQty;
    public String unitPrice;
    public String totalPrice;
    public String itemSubTotalPrice;
    public String matName;
    public int finalOrderQty;
    public String orderItemId;
    public String orderNum;
    public String orderId;
    public String orderItemStatus;
    public String itemStatus;
    public int discountAmt;
    public int discount;
    public String matCode;
    public String tax1Id;
    public String tax1Amt;
    public String tax1Name;
    public String tax1Pctg;
    public String tax2Id;
    public String tax2Amt;
    public String tax2Name;
    public String tax2Pctg;
    public String maxRetailPrice;
    public String companyBranchId;
    public String createdBy;
    public String updatedBy;
    public String invoiceType;
    public String priceCalc;
    public String vehMake;
    public String vehModel;
    public String prdBrand;
    public String hsnCode;
    public String isGst;
    public Object vehicleVariant;
    public Object vehicleDetails;
    public Object fuelType;
    public Object vehicleId;
    public Object matGenericId;
    public String materialType;
    public Object vinNum;
    public Object vehicleNumber;
    public Object materialPackageId;
    public Object isMatPackage;
    public String materialUOM;
    public Object quantityPerUom;
    public String customerCode;
    public String regionCode;
    public String customerKCategory;
    public String customerCategoryName;
    public String invoiceDt;
    public String isFullInvoiced;
    public Object maxDiscount;
    public Object purchaseDiscount;
    public String customerName;
    public String customerId;
    public String vehSegment;
    public String costPrice;
    public String totalCostPrice;
    public String parentCompanyBranchId;
    public ArrayList<MatStockIssueList> matStockIssueList;
}