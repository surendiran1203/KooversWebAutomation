package api.POJO.CreateCustomer_CreditLock;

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
public class Customer {

    public String companyBranchId;
    public String isFastDelivery;
    public String name;
    public String description;
    public String city;
    public String location;
    public String region;
    public String gstin;
    public String bankVid;
    public Address address;
    public DeliveryAddress deliveryAddress;
    public ArrayList<CustomerContactList> customerContactList;
    public String custCatgId;
    public String categoryName;
    public String customerType;
    public String tin;
    public String cashOutstandingLimit;
    public String creditOutstandingLimit;
    public String creditOutstandingDays;
    public String cashOutstandingDays;
    public String dispatchRoute;
    public String createdBy;
    public String updatedBy;
    public String isActive;
    public String phoneNumber;
    public String mobileNumber;
    public String email;
    @JsonProperty("kCategory")
    public String kCategory;
    public String primaryServiceOffered;
    public String status;
    public String secondaryServiceOffered;
    public String vehSegment;
    public String state;
    public String pinCode;
    public String teleCallerId;
    public String teleCallerName;
    @JsonProperty("kEmpId")
    public String kEmpId;
    @JsonProperty("kEmpName")
    public String kEmpName;
    public String isCustomerCodeRequired;
    public String longitude;
    public String lattitude;
    public String isTcsDeduct;
    public String parentCompanyBranchId;
    public String preferredTransportVendor;

}
