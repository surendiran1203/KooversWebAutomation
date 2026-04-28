package api.POJO.MaterialManagement;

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
public class AddStockEntryByPartCode {

    public String materialUOM;
    public String materialName;
    public String materialMRP;
    public String materialId;
    public String matCode;
    public String materialType;
    public String batchDiscountPercentage;
    public String materialCategoryId;
    public String materialCategoryName;
    public String materialSubCategoryName;
    public String materialSubCategoryId;
    public String batchGoodsReceivedDate;
    public String batchQuantity;
    public String createdBy;
    public String updatedBy;
    public String kpartNum;
    public Object vehMake;
    public Object vehModel;
    public String prdBrand;
    public Object matGenericId;
    public Object vehicleId;
    public Object vehicleVariant;
    public Object vehicleDetails;
    public String quantityPerUom;
    public String hsnCode;
    public String tax1Id;
    public String tax2Id;
    public String vehSegment;
    public String stockMatId;
    public String rackNumber;
    public String tax1Pctg;
    public String tax2Pctg;
    public String tax1Amt;
    public String tax2Amt;
    public String turnOverDiscount;
    public String cashDiscount;
    public String taxableAmount;
    public String vendorInvoiceNum;
    public double materialCostPrice;
    public String warehouseId;
    public String warehouseName;
    public String companyBranchId;
    public String vendorId;
    @JsonProperty("vendorName")
    public String vendorName;
    public String vendorCode;
    public String procuredById;
    public String procuredByName;
    public String grnCreatedById;
    public String grnCreatedByName;
    public String parentCompanyBranchId;
    public String vdrInvoiceDt;
    public ArrayList<Object> materialPriceList;
}
