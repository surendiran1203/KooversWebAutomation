package api.POJO.ApproverIGST_Invoice;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@JsonIgnoreProperties
public class ShippingAddress {
    public String id;
    public String createdBy;
    public String updatedBy;
    public String addressDescription1;
    public Object addressDescription2;
    public String location;
    public String city;
    public String state;
    public String country;
    public String pinCode;
    public String isActive;
    public Object phoneNumber;
    public Object landmark;
    public String customerId;
    public String type;
    public Object lattitude;
    public Object longitude;
}
