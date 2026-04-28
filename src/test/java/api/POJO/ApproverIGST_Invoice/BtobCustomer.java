package api.POJO.ApproverIGST_Invoice;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@JsonIgnoreProperties
public class BtobCustomer {
    public String id;
    public String createdBy;
    public String updatedBy;
    public String companyBranchId;
    public String custCatgId;
    public String name;
    public String description;
    public String categoryName;
    public String city;
    public String location;
    public String registeredDate;
    public String status;
    public String addressId;
    public String deliveryAddressId;
    public Object websiteUrl;
    public Object fbPageUrl;
    public String phoneNumber;
    public String mobileNumber;
    public Object faxNumber;
    public String email;
    public String tin;
    public Object customerContactList;
    public Object custCompanyBranchId;
    public Address address;
    public Object deliveryAddress;
    public Object customerCategory;
    public Object userName;
    public Object btobCustomerMessage;
    public String isActive;
    public Object relatedCustomerId;
    public Object relationType;
    public Object turnoverDiscount;
    public Object incentiveDiscount;
    public Object additionalDiscount;
    public String dispatchRoute;
    public String cashOutstandingLimit;
    public String creditOutstandingLimit;
    public String creditOutstandingDays;
    public String cashOutstandingDays;
    public String salesTargetMonthly;
    public String gstin;
    public Object activationCode;
    public Object btobcustomerContactMessage;
    public String kEmpId;
    public String kEmpName;
    public String kCategory;
    public Object isTandCagreed;
    public String primaryServiceOffered;
    public String secondaryServiceOffered;
    public Object callStatus;
    public Object callRemarks;
    public Object callUpdateDate;
    public Object offerPromoCode;
    public String teleCallerName;
    public String teleCallerId;
    public String region;
    public Object zone;
    public String lattitude;
    public String longitude;
    public String state;
    public Object contactPersonName;
    public Object contactPersonRole;
    public String customerCode;
    public Object regionCode;
    public Object isCustomerCodeRequired;
    public String customerType;
    public String pinCode;
    public String vehSegment;
    public Object isBocUserRequired;
    public Object addressList;
    public Object appliedPromoCode;
    public Object priceListName;
    public Object priceListNum;
    public String parentCompanyBranchId;
    public String isTcsDeduct;
    public String gstFileName;
    public String mediaDomainURI;
    public String mediaGstFolderPath;
    public String bankVid;
    public Object profileFileName;
    public String preferredTransportVendor;
    public String isFastDelivery;
}