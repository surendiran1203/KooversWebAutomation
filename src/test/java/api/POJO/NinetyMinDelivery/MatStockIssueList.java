package api.POJO.NinetyMinDelivery;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class MatStockIssueList {
    public String matCode;
    public String rackNumber;
    public int issueQuantity;
    public double purchaseDiscount;
    public String materialSubCategoryId;
    public String materialSubCategoryName;
}
