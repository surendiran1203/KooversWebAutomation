package api.POJO.CreteCustomer;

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
public class CreateCustomer {
    public String companyBranchId;
    public String isFastDelivery;
    public String name;
    public String description;
    public String city;
    @JsonProperty("location")
    public String location;
    @JsonProperty("region")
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
    public String kCategory;
    public String primaryServiceOffered;
    public String status;
    public String secondaryServiceOffered;
    public String vehSegment;
    public String state;
    public String pinCode;
    public String teleCallerId;
    public String teleCallerName;
    public String kEmpId;
    public String kEmpName;
    public String regionCode;
    public String isCustomerCodeRequired;
    public String longitude;
    public String lattitude;
    public String isTandCagreed;
    public String parentCompanyBranchId;
    public String preferredTransportVendor;
}
