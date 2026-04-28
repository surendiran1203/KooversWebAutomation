package api.POJO.PurchaseOrder_Invoice;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@JsonIgnoreProperties
public class PurchaseOrderItemsList {
    public String matId;
    public String matName;
    public String prdBrand;
    public String orderQty;
    public String isActive;
    public String materialCategoryId;
    public String materialCategoryName;
    public String matCode;
    public String kpartNum;
    public String unitRate;
    public String companyBranchId;
    public String createdBy;
    public String updatedBy;
    public String vehMake;
    public String shipToId;
    public String shipToName;
    public String materialType;
    public String vendorCode;
    public String tax1Id;
    public String tax2Id;
    public String vehSegment;
    public String stockMatId;
    public String hsnCode;
    public String vendorId;
    public String vendorName;
    public String parentCompanyBranchId;
    public String materialSubCategoryId;
    public String materialSubCategoryName;
    public String uom;
}
