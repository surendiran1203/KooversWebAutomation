package api.POJO.CreateCreditNote;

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
public class CreateCreditNote {
    public ArrayList<PosInvoiceItem> posInvoiceItems;
    public int invoiceTotalAmount;
    public String invoiceSubTotalAmount;
    public String customerName;
    public String customerId;
    public String btobCustomerId;
    public String tax1Id;
    public String tax1Name;
    public String tax1Pctg;
    public double tax1Amt;
    public int tax2Amt;
    public int tax3Amt;
    public int tax4Amt;
    public String tax5Id;
    public String tax5Name;
    public String tax5Pctg;
    public double tax5Amt;
    public int tax6Amt;
    public int tax7Amt;
    public int tax8Amt;
    public double tax1TaxableAmt;
    public int tax2TaxableAmt;
    public int tax3TaxableAmt;
    public int tax4TaxableAmt;
    public double tax5TaxableAmt;
    public int tax6TaxableAmt;
    public int tax7TaxableAmt;
    public int tax8TaxableAmt;
    public int tax9TaxableAmt;
    public int tax10TaxableAmt;
    public int tax11TaxableAmt;
    public int tax12TaxableAmt;
    public String createdBy;
    public String updatedBy;
    public String paymentStatus;
    public String invoiceType;
    public String invoiceDt;
    public String invoiceStatus;
    public int transportAmount;
    public String isGst;
    public String isSendNotification;
    @JsonProperty("kEmpId")
    public String kEmpId;
    @JsonProperty("kEmpName")
    public String kEmpName;
    public String vehSegment;
    public String assignedToId;
    public String assignedToName;
    public String region;
    public String city;
    public String invoicedBy;
    public String refInvoiceNum;
    public String refInvoiceId;
    public String refInvoiceDt;
    public String regionCode;
    public String customerKCategory;
    public String customerCode;
    public String shippingAddressId;
    public String shippingAddressDesc;
    public String gstin;
    public String billingAddressId;
    public String customerCategoryName;
    public String companyBranchId;
    public String parentCompanyBranchId;
    public String invoiceComments;
}
