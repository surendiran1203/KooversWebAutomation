package api.POJO.UpdatePartsOrder;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.util.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@JsonIgnoreProperties
public class UpdatePartOrder {
    public String id;
    public String createdBy;
    public String updatedBy;
    public String orderNum;
    public String orderDt;
    public Object orderCancelDt;
    public String shippingAddressId;
    public String orderStatus;
    public String orderComments;
    public String customerId;
    public String customerName;
    public String companyBranchId;
    public String btobCustomerId;
    public Object rowNumber;
    public Object companyBranch;
    public Object btobCustomer;
    public String isActive;
    public String isStatusLog;
    public Object isReturnItems;
    public ArrayList<PosOrderItem> posOrderItems;
    public Object posOrderReturnItems;
    public Object posOrderStatusLog;
    public Object posOrderDispatch;
    public Object billingAddress;
    public Object shippingAddress;
    public String billingAddressId;
    public Object invoiceNum;
    public Object invoiceDt;
    public Object paymentType;
    public String orderType;
    public String paymentStatus;
    public Object pymtRcvdAmt;
    public Object balAmt;
    public String orderTotalAmount;
    public String orderSubTotalAmount;
    public Object tax1Id;
    public int tax1Amt;
    public Object tax2Id;
    public int tax2Amt;
    public Object tax3Id;
    public int tax3Amt;
    public Object surcharge1Id;
    public int surcharge1Amt;
    public Object surcharge2Id;
    public int surcharge2Amt;
    public Object surcharge3Id;
    public int surcharge3Amt;
    public Object isBtobOrder;
    public Object cancelComments;
    public Object dispatchRoute;
    public Object btocCustomerId;
    public Object btocCustName;
    public Object btocCustMobileNumber;
    public String vehicleNumber;
    public Object jobCardNumber;
    public Object billingAddr;
    public Object shippingAddr;
    public String orderEnqNum;
    public Object isSendNotification;
    public Object notificationMessage;
    public Object pgTransId;
    public Object promoCode;
    public Object promoAppliedAmt;
    public Object isPromoCodeApplied;
    public Object paymentTransactionNo;
    public String assignedToId;
    public String assignedToName;
    public String etaDt;
    @JsonProperty("kEmpId")
    public String kEmpId;
    @JsonProperty("kEmpName")
    public String kEmpName;
    public String region;
    public Object materialPriceList;
    public Object regionalBranchId;
    public String soId;
    public String orderEnqConfirmedDt;
    public String customerCode;
    public String regionCode;
    public String customerKCategory;
    public String customerCategoryName;
    public String vehSegment;
    public Object tax1Name;
    public Object tax1Pctg;
    public Object tax2Name;
    public Object tax2Pctg;
    public Object tax3Name;
    public Object tax3Pctg;
    public Object tax4Id;
    public Object tax4Name;
    public int tax4Amt;
    public Object tax4Pctg;
    public Object tax5Id;
    public Object tax5Name;
    public int tax5Amt;
    public Object tax5Pctg;
    public Object tax6Id;
    public Object tax6Name;
    public int tax6Amt;
    public Object tax6Pctg;
    public Object tax7Id;
    public Object tax7Name;
    public int tax7Amt;
    public Object tax7Pctg;
    public Object tax8Id;
    public Object tax8Name;
    public int tax8Amt;
    public Object tax8Pctg;
    public Object insuranceProvider;
    public Object insuranceNumber;
    public Object claimNumber;
    public Object serviceCategory;
    public String parentCompanyBranchId;
    public Object totalDiscountAmount;
}
