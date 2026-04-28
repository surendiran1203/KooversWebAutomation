package api.POJO.Invoice;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString

public class AddCustomerPriceList {
    public String isActive;
    public String companyBranchId;
    public String createdBy;
    public String updatedBy;
    public String customerId;
    public String customerName;
    public String customerCode;
    public String prdBrand;
    public String materialType;
    public String discount;
    public String agreedDiscount;
    public String turnOverDiscount;
    public String priceListStatus;
    public String materialKcategoryName;
    public String materialCategoryName;
    public String materialCategoryId;
    public String materialSubCategoryName;
    public String materialSubCategoryId;
    public String vehSegment;
    public int productBrandsId;
    public String priceListName;
    public String priceListType;
    public String type;
    public String parentCompanyBranchId;
}
