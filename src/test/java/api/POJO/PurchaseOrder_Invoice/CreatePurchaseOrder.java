package api.POJO.PurchaseOrder_Invoice;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

import java.util.ArrayList;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@JsonIgnoreProperties
public class CreatePurchaseOrder {
    public String poDt;
    public String vendorId;
    public String vendorName;
    public String vendorCode;
    public String poNum;
    public Object dlvyAddressId;
    public String poStatus;
    public ArrayList<PurchaseOrderItemsList> purchaseOrderItemsList;
    public String poApprovedDate;
    public String isActive;
    public String companyBranchId;
    public String createdBy;
    public String updatedBy;
    public String parentCompanyBranchId;
    public String shipToId;
    public String shipToName;
}
