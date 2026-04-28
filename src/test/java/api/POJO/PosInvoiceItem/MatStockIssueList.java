package api.POJO.PosInvoiceItem;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@JsonIgnoreProperties
public class MatStockIssueList {
    public String matCode;
    public String rackNumber;
    public String issueQuantity;
    public String purchaseDiscount;
    public String stockMatId;
    public String turnOverDiscount;
    public String cashDiscount;
}
