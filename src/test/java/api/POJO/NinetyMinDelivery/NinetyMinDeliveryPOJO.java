package api.POJO.NinetyMinDelivery;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.util.ArrayList;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString

public class NinetyMinDeliveryPOJO {
    public ArrayList<PosInvoiceItem> posInvoiceItems;
    public String invoiceTotalAmount;
    public String invoiceSubTotalAmount;
    public String subTotalAmtAfterDisc;
    public String customerName;
    public String customerId;
    public String btobCustomerId;
    public String billingAddressId;
    public String shippingAddressId;
    public String tax4Id;
    public String tax4Name;
    public String tax4Pctg;
    public String tax4Amt;
    public String tax8Id;
    public String tax8Name;
    public String tax8Pctg;
    public String tax8Amt;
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
    public String invoiceDt;
    public String invoiceStatus;
    public Object dispatchRoute;
    public String isGst;
    public String shippingAddressDesc;
    public String isSendNotification;
    @JsonProperty("kEmpId")
    public String kEmpId;
    @JsonProperty("kEmpName")
    public String kEmpName;
    public String region;
    public String invoicedBy;
    public String regionCode;
    public String customerKCategory;
    public String customerCategoryName;
    public String customerCode;
    public String gstin;
    public String city;
    public String orderId;
    public String whId;
    public String vehSegment;
    @JsonProperty("kInvoiceType")
    public String kInvoiceType;
    public String location;
    public String parentCompanyBranchId;
    public String pymtDt;
    public String paymentMode;
}
