package api.POJO;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@JsonIgnoreProperties
public class ApproveReturn {
    @JsonIgnoreProperties("id")
    public String id;
    public String updatedBy;
    public String approvedById;
    public String approvedByName;
    public String approvedRemarks;
    public String approvedDate;
    public String approvedStatus;

}
