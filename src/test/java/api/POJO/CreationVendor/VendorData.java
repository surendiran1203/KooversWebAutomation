package api.POJO.CreationVendor;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@JsonIgnoreProperties
public class VendorData {
    public String name;
    public String bankName;
    public String bankBranch;
    public String bankAccountNumber;
    public String ifscCode;
    public String isVendorCodeRequired;
    public String description;
    public String websiteUrl;
    public Address address;
    public WareHouseAddress wareHouseAddress;
    public String city;
    public String location;
    public String contact1Name;
    public String contact1Email;
    public String contact1PhoneNum;
    public String gstin;
    public String contact2Name;
    public String contact2Email;
    public String contact2PhoneNum;
    public String companyBranchId;
    public String createdBy;
    public String updatedBy;
    public String region;
    public String vehSegment;
    public String state;
    public String prdBrand;
    public String purchaseDiscount;
    public String status;
    public String isMsme;
    public String type;
    public String msmeNumber;
    public String msmeRegDt;
    public String registeredDate;
    public String noOfBranch;
    public String turnOverDiscount;
    public String cashDiscount;
    public String paymentTerms;
    public String lattitude;
    public String documentName;
    public String vendorCategory;
    public String longitude;
}
