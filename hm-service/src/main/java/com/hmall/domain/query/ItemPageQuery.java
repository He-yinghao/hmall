package com.hmall.domain.query;

import com.hmall.common.domain.PageQuery;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

@ApiModel(description = "商品分页查询条件")
public class ItemPageQuery extends PageQuery {
    @ApiModelProperty("搜索关键字")
    private String key;
    @ApiModelProperty("商品分类")
    private String category;
    @ApiModelProperty("商品品牌")
    private String brand;
    @ApiModelProperty("价格最小值")
    private Integer minPrice;
    @ApiModelProperty("价格最大值")
    private Integer maxPrice;

    public ItemPageQuery() {
    }

    public String getKey() {
        return this.key;
    }

    public String getCategory() {
        return this.category;
    }

    public String getBrand() {
        return this.brand;
    }

    public Integer getMinPrice() {
        return this.minPrice;
    }

    public Integer getMaxPrice() {
        return this.maxPrice;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setMinPrice(Integer minPrice) {
        this.minPrice = minPrice;
    }

    public void setMaxPrice(Integer maxPrice) {
        this.maxPrice = maxPrice;
    }

    public String toString() {
        return "ItemPageQuery(key=" + this.getKey() + ", category=" + this.getCategory() + ", brand=" + this.getBrand() + ", minPrice=" + this.getMinPrice() + ", maxPrice=" + this.getMaxPrice() + ")";
    }

    public boolean equals(final Object o) {
        if (o == this) return true;
        if (!(o instanceof ItemPageQuery)) return false;
        final ItemPageQuery other = (ItemPageQuery) o;
        if (!other.canEqual((Object) this)) return false;
        if (!super.equals(o)) return false;
        final Object this$key = this.getKey();
        final Object other$key = other.getKey();
        if (this$key == null ? other$key != null : !this$key.equals(other$key)) return false;
        final Object this$category = this.getCategory();
        final Object other$category = other.getCategory();
        if (this$category == null ? other$category != null : !this$category.equals(other$category)) return false;
        final Object this$brand = this.getBrand();
        final Object other$brand = other.getBrand();
        if (this$brand == null ? other$brand != null : !this$brand.equals(other$brand)) return false;
        final Object this$minPrice = this.getMinPrice();
        final Object other$minPrice = other.getMinPrice();
        if (this$minPrice == null ? other$minPrice != null : !this$minPrice.equals(other$minPrice)) return false;
        final Object this$maxPrice = this.getMaxPrice();
        final Object other$maxPrice = other.getMaxPrice();
        if (this$maxPrice == null ? other$maxPrice != null : !this$maxPrice.equals(other$maxPrice)) return false;
        return true;
    }

    protected boolean canEqual(final Object other) {
        return other instanceof ItemPageQuery;
    }

    public int hashCode() {
        final int PRIME = 59;
        int result = super.hashCode();
        final Object $key = this.getKey();
        result = result * PRIME + ($key == null ? 43 : $key.hashCode());
        final Object $category = this.getCategory();
        result = result * PRIME + ($category == null ? 43 : $category.hashCode());
        final Object $brand = this.getBrand();
        result = result * PRIME + ($brand == null ? 43 : $brand.hashCode());
        final Object $minPrice = this.getMinPrice();
        result = result * PRIME + ($minPrice == null ? 43 : $minPrice.hashCode());
        final Object $maxPrice = this.getMaxPrice();
        result = result * PRIME + ($maxPrice == null ? 43 : $maxPrice.hashCode());
        return result;
    }
}
