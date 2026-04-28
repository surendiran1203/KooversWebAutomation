package api.POJO;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@JsonIgnoreProperties

public class ReturnOrderItem {



    public String id;
    public String returnComments;
    public String itemReturnQty;
    public String itemStatus;
    public String returnRackNumber;
    @JsonProperty("kInvoiceType")
    public String kInvoiceType;
    public String assignedToId;
    public String assignedToName;

}
