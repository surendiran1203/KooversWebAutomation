package api.POJO.GRNCreation;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@JsonIgnoreProperties
// import com.fasterxml.jackson.databind.ObjectMapper; // version 2.11.1
// import com.fasterxml.jackson.annotation.JsonProperty; // version 2.11.1
/*
 * ObjectMapper om = new ObjectMapper(); Root[] root =
 * om.readValue(myJsonString, Root[].class);
 */
public class GRNCreation {
    public String purchaseOrderItemId;
    public String purchaseOrderId;
    public String rackNumber;
    public String matCode;
    public String materialMRP;
    public String materialName;
    public String materialId;
    public String companyBranchId;
    public String batchDiscountPercentage;
    public String turnOverDiscount;
    public String cashDiscount;
    public String taxableAmount;
    public String tax1Pctg;
    public String tax2Pctg;
    public String tax1Id;
    public String tax2Id;
    public String tax1Amt;
    public String tax2Amt;
    public String materialCategoryId;
    public String materialCategoryName;
    public String batchQuantity;
    public String materialCostPrice;
    public String batchGoodsReceivedDate;
    public String stockEntryDate;
    public String vdrInvoiceDt;
    public String vendorInvoiceNum;
    public String vendorId;
    public String vendorCode;
    public String createdBy;
    public String updatedBy;
    public String vendorName;
    public String vehMake;
    public Object vehModel;
    public String prdBrand;
    public Object matGenericId;
    public String materialType;
    public Object vehicleDetails;
    public Object fuelType;
    public String warehouseId;
    public String warehouseName;
    public String procuredById;
    public String procuredByName;
    public String grnCreatedByName;
    public String grnCreatedById;
    public Object quantityPerUom;
    public String hsnCode;
    public String stockMatId;
    public String vehSegment;
    public String materialSubCategoryName;
    public String materialSubCategoryId;
    public String parentCompanyBranchId;
    public String batchPurchaseOrderNumber;
    public int salesOrderQty;
    public String tax1Name;
    public String tax2Name;
}
