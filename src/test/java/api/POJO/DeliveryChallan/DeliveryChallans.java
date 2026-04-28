package api.POJO.DeliveryChallan;

import api.POJO.PosInvoiceItem.PosInvoiceItems;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.util.ArrayList;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString

@JsonIgnoreProperties(ignoreUnknown = true)
public class DeliveryChallans

{

    public ArrayList<PosInvoiceItem> posInvoiceItems;
    public String invoiceTotalAmount;
    public int tcsAmount;
    public String invoiceSubTotalAmount;
    public String customerName;
    public String customerId;
    public String btobCustomerId;
    public String billingAddressId;
    public String shippingAddressId;
    public int tax1Amt;
    public int tax2Amt;
    public String tax3Id;
    public String tax3Name;
    public double tax3Amt;
    public String tax3Pctg;
    public int tax4Amt;
    public int tax5Amt;
    public int tax6Amt;
    public String tax7Id;
    public String tax7Name;
    public String tax7Pctg;
    public double tax7Amt;
    public int tax8Amt;
    public int tax1TaxableAmt;
    public int tax2TaxableAmt;
    public double tax3TaxableAmt;
    public int tax4TaxableAmt;
    public int tax5TaxableAmt;
    public int tax6TaxableAmt;
    public double tax7TaxableAmt;
    public int tax8TaxableAmt;
    public int tax9TaxableAmt;
    public int tax10TaxableAmt;
    public int tax11TaxableAmt;
    public int tax12TaxableAmt;
    public String createdBy;
    public String updatedBy;
    public String companyBranchId;
    public String paymentStatus;
    public String paymentType;
    public String invoiceType;
    public String invoiceDt;
    public String invoiceStatus;
    public String customerKCategory;
    public int transportAmount;
    public String whId;
    public String whName;
    public String vehicleNumber;
    public String isGst;
    public String shippingAddressDesc;
    public String promoAppliedAmt;
    public String paymentTransactionNo;
    public String isSendNotification;
    @JsonProperty("kEmpId")
    public String kEmpId;
    @JsonProperty("kEmpName")
    public String deliveryDt;
    public String assignedToId;
    public String assignedToName;
    @JsonProperty("eWayBillNum")
    public String eWayBillNum;
    public String customerPONumber;
    public String region;
    public ArrayList<Object> materialPriceList;
    public String dispatchMode;
    public String matPickupAddressId;
    public String invoicedBy;
    public String invoiceNum;
    public String regionCode;
    public String customerCode;
    public String parentCompanyBranchId;
    public String filingStatus;
    public String approvedBy;
    public String gstin;
    public String city;
    public String customerCategoryName;
    public String vehSegment;
}
