package api.POJO.CreateCustomer_CreditLock;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@JsonIgnoreProperties
public class CustomerContactList {
    public String firstName;
    public String lastName;
    public String phoneNumber;
    public String mobileNumber;
    public String email;
    public String createdBy;
    public String updatedBy;
    public String isActive;
}
