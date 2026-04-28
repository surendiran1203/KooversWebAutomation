package api.POJO.CreationVendor;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@JsonIgnoreProperties
public class WareHouseAddress {
    public String addressDescription1;
    public String location;
    public String city;
    public String state;
    public String country;
    public String pinCode;
    public String createdBy;
    public String updatedBy;
    public String isActive;
}
