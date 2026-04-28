package api.POJO.ApproverIGST_Invoice;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@JsonIgnoreProperties
public class CompanyBranch {
    public String id;
    public String createdBy;
    public String updatedBy;
    public String companyId;
    public Object company;
    public String companyBranchCode;
    public String parentBranchId;
    public String branchName;
    public String description;
    public String addressId;
    public String location;
    public String city;
    public String kBranchName;
    public String lattitude;
    public String longitude;
    public Object status;
    public String isActive;
    public String subStartDate;
    public Object subEndDate;
    public Address address;
    public Object imageMediaId;
    public Object imageMedia;
    public Object companyContactList;
    public Object servicesList;
    public String category;
    public String type;
    public String cin;
    public String openTime;
    public String closeTime;
    public Object mapMediaId;
    public Object mapMedia;
    public Object parentCompanyBranch;
    public String tin;
    public String serviceTaxNumber;
    public Object restDomainUrl;
    public Object mobileHomePageUrl;
    public String bocHomePageUrl;
    public String securityCode;
    public String vehicleMakeList;
    public String phoneNumber;
    public String mobileNumber;
    public String email;
    public Object compImgFileName;
    public String gstin;
    public Object holiday;
    public Object activationCode;
    public String isTandCagreed;
    public Object contactPersonName;
    public Object contactPersonRole;
    public Object isExistingCustomer;
    public Object salesArea;
    public String mediaDomainUri;
    public String mediaFolderPath;
    public Object feedbackRating;
    public Object averageRating;
    public Object distance;
    public String numOfBays;
    public String state;
    public String kRegionalBranchId;
    public String region;
    public String regionCode;
    public Object logoImgFileName;
    public String smsTransSenderId;
    public String emailTransSenderId;
    public String emailPromoSenderId;
    public String smsPromoSenderId;
    public String emailTransDisplayName;
    public String emailPromoDisplayName;
    public String wareHouseId;
    public Object merchantCode;
    public Object merchantSaltKey;
    public String pinCode;
    public String vehSegment;
    public Object einvClientCode;
    public Object einvUserCode;
    public Object einvPassword;
    public Object roleId;
    public Object gstFileName;
    public String kcategory;
    public String kempId;
    public String kempName;
}
