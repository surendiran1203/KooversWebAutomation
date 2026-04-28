package api.POJO.PurchasePojo;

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
public class CreatePurchaseorder {
    public String poDt;
    public String vendorId;
    public String vendorName;
    public String vendorCode;
    public String poNum;
    public Object dlvyAddressId;
    public String poStatus;
    public ArrayList<PurchaseOrderItemlist> purchaseOrderItemsList;
    public String poApprovedDate;
    public String isActive;
    public String companyBranchId;
    public String createdBy;
    public String updatedBy;
    public String parentCompanyBranchId;
    public String shipToId;
    public String shipToName;

    public void poApprovedDate(String s) {
    }

    public void poDt(String s) {

    }
}
