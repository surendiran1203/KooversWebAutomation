package api.POJO.GRNCreation;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

import java.util.ArrayList;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@JsonIgnoreProperties
public class GRNVendorInvoice {
    public ArrayList<VendorInvoiceItemsList> vendorInvoiceItemsList;
    public String invoiceTotalAmount;
    public String invoiceSubTotalAmount;
    public String vendorId;
    public String vendorName;
    public String vendorCode;
    public String goodsReceivedDt;
    public String invoiceStatus;
    public int tcsAmount;
    public String paymentType;
    public String invoiceDt;
    public String invoiceNum;
    public String dispatchDt;
    public String ewaybillNumber;
    public String shiptoCompanyName;
    public String billtoCompanyName;
    public String transportMode;
    public String transportDestLoc;
    public String billingAddressId;
    public String shippingAddressId;
    public String invoiceCreatedByName;
    public String companyBranchId;
    public String parentCompanyBranchId;
    public String createdBy;
    public String updatedBy;
    public String invoiceType;
    public int tax1Amt;
    public int tax2Amt;
    public String tax3Id;
    public String tax3Name;
    public String tax3Amt;
    public String tax3Pctg;
    public int tax4Amt;
    public int tax5Amt;
    public int tax6Amt;
    public String tax7Id;
    public String tax7Name;
    public String tax7Pctg;
    public String tax7Amt;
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
    public String isManageInventory;
    public String gstin;
    public String grnNumber;
    public String grnDt;
}
