package api.POJO;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@JsonIgnoreProperties
public class ReturnOrder {

    public String hsnCode;
    public String matCode;
    public String materialName;
    public String materialType;
    public String materialId;
    public String parentCompanyBranchId;
    public String companyBranchId;
    public String turnOverDiscount;
    public String cashDiscount;
    public String materialCategoryId;
    public String materialCategoryName;
    public String materialSubCategoryName;
    public String materialSubCategoryId;
    public String updatedBy;
    public String createdBy;
    public String vehMake;
    public Object vehModel;
    public String prdBrand;
    public String orderItemId;
    public Object matGenericId;
    public Object vehicleId;
    public Object vehicleVariant;
    public String warehouseId;
    public Object vehicleDetails;
    public String materialUOM;
    public String vehSegment;
    public String kpartNum;
    public Object fuelType;
    public Object stockMatId;
    public String invoiceId;
    public String invoiceNum;
    public String grnCreatedByName;
    public String grnCreatedById;
    public Object quantityPerUom;
    public String orderId;
    public String regionCode;
    public String isOffers;
    public Object btocCustomerId;
    public Object customerVehicleId;
    public Object vehicleNumber;
    public String invoiceItemId;
    public String stockType;
    public String returnComments;
    public String itemReturnDt;
    public String batchQuantity;
    public String batchGoodsReceivedDate;
    public String tax1Id;
    public String tax1Name;
    public String tax1Amt;
    public String tax2Id;
    public String tax2Name;
    public String itemStatus;
    public String tax2Amt;
    public String tax1Pctg;
    public String tax2Pctg;
    public String rackNumber;
    public String btobCustomerId;
    public String customerCode;
    public String approvedStatus;
    public String vdrInvoiceDt;
    public String salesOrderNum;
    public String returnType;
    public String customerName;
    public String materialUnitPrice;
    public String materialMRP;
    public String batchDiscountPercentage;
    public String taxableAmount;
    public String materialCostPrice;
    public String isActive;

}
