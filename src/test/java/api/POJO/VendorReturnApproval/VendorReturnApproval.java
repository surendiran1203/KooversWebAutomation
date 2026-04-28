package api.POJO.VendorReturnApproval;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@JsonIgnoreProperties
public class VendorReturnApproval {
    public String id;
    public String createdBy;
    public String updatedBy;
    public String materialId;
    public Object material;
    public String issueDate;
    public int issueQuantity;
    public int matAvailableQty;
    public String issueComments;
    public String issuedBy;
    public String issuedTo;
    public String isActive;
    public Object materialUOM;
    public String materialName;
    public String matCode;
    public Object user;
    public Object stockIssueBatchList;
    public Object batchInventoryList;
    public String companyBranchId;
    public Object companyBranch;
    public Object requestId;
    public Object issueNo;
    public Object requestStatus;
    public Object requestedBy;
    public int requestedQty;
    public Object requestedDate;
    public Object deptId;
    public Object deptCode;
    public Object department;
    public String matCatId;
    public Object brandId;
    public Object materialCategory;
    public int latestPurchasePrice;
    public String invoiceId;
    public String invoiceItemId;
    public String invoiceNum;
    public Object dcNum;
    public String itemReturnDt;
    public String returnComments;
    public int itemReturnQty;
    public String vendorId;
    public String vendorName;
    public String matCatName;
    public Object reqWhId;
    public Object reqWhName;
    public Object reqWhCode;
    public String issueWhId;
    public String issueWhName;
    public Object issueWhCode;
    public Object issueToId;
    public Object issueToName;
    public Object issueToCode;
    public Object jobCardId;
    public Object kpartNum;
    public Object vehicleNumber;
    public Object jobCardNum;
    public Object btocCustomerId;
    public Object customerVehicleId;
    public Object vehMake;
    public Object vehModel;
    public String prdBrand;
    public Object jobCardDetailsId;
    public Object vehicleVariant;
    public Object vehicleId;
    public Object matGenericId;
    public String materialType;
    public Object orderId;
    public Object fuelType;
    public Object vehicleDetails;
    public Object isOffers;
    public Object materialPackageId;
    public Object isMatPackage;
    public Object quantityPerUom;
    public int damageReturnQty;
    public String vehSegment;
    public String rackNumber;
    public Object purchaseDiscount;
    public String maxRetailPrice;
    public String stockMatId;
    public Object turnOverDiscount;
    public Object cashDiscount;
    public Object debitNoteNum;
    public Object materialKcategoryName;
    public String approvedById;
    public String approvedStatus;
    public String approvedDate;
    public String issueType;
    public String approvedRemarks;
    public String parentCompanyBranchId;
    public String materialSubCategoryName;
    public String materialSubCategoryId;
    public String totalPrice;
    public String returnType;
    public String vendorCode;
    public Object itemStatus;

}
