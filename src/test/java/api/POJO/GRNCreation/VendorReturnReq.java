package api.POJO.GRNCreation;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@JsonIgnoreProperties
public class VendorReturnReq {

    public String createdBy;
    public String updatedBy;
    public String matCode;
    public String materialName;
    public Object materialUOM;
    public String companyBranchId;
    public String vendorId;
    public String vendorName;
    public Object orderId;
    public String materialSubCategoryName;
    public String materialSubCategoryId;
    public String materialType;
    public String matCatId;
    public String matCatName;
    public Object materialPackageId;
    public Object isMatPackage;
    public String parentCompanyBranchId;
    public Object quantityPerUom;
    public String prdBrand;
    public String itemReturnQty;
    public String invoiceNum;
    public String invoiceId;
    public Object brandId;
    public String materialId;
    public String isActive;
    public String itemReturnDt;
    public String issueDate;
    public String totalPrice;
    public String maxRetailPrice;
    public String rackNumber;
    public String approvedStatus;
    public String issueType;
    public String returnType;
    public String returnComments;
    public String issueComments;
    public String issueQuantity;
    public String issuedBy;
    public String issuedTo;
    public String invoiceItemId;
    public String issueWhId;
    public String vehSegment;
    public String issueWhName;
    public String vendorCode;
    public String stockMatId;
    public String itemStatus;
}
