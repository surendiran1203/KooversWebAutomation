package api.POJO.CreateInvoiceKVCustomer;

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
public class CreateInvoiceKvCustomers {
    public ArrayList<PosInvoiceItem> posInvoiceItems;
    public int invoiceTotalAmount;
    public Object tcsAmount;
    public String invoiceSubTotalAmount;
    public String customerName;
    public String customerId;
    public String btobCustomerId;
    public String billingAddressId;
    public String shippingAddressId;
    public int tax1Amt;
    public int tax2Amt;
    public int tax3Amt;
    public String tax4Id;
    public String tax4Name;
    public String tax4Pctg;
    public double tax4Amt;
    public int tax5Amt;
    public int tax6Amt;
    public int tax7Amt;
    public String tax8Id;
    public String tax8Name;
    public String tax8Pctg;
    public double tax8Amt;
    public int disc1Amt;
    public int tax1TaxableAmt;
    public int tax2TaxableAmt;
    public int tax3TaxableAmt;
    public double tax4TaxableAmt;
    public int tax5TaxableAmt;
    public int tax6TaxableAmt;
    public int tax7TaxableAmt;
    public double tax8TaxableAmt;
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
    public String kEmpId;
    public String kEmpName;
    public String assignedToId;
    public String assignedToName;
    public String customerPONumber;
    public String region;
    public String dispatchMode;
    public String matPickupAddressId;
    public String invoicedBy;
    public String invoicedById;
    public String invoiceNum;
    public String regionCode;
    public String customerCode;
    public String parentCompanyBranchId;
    public String filingStatus;
    public String approvedBy;
    public String city;
    public String customerCategoryName;
    public String vehSegment;
}
