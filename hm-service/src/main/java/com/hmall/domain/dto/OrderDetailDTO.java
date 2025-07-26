package com.hmall.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.experimental.Accessors;

@ApiModel(description = "订单明细条目")
@Accessors(chain = true)
public class OrderDetailDTO {
    @ApiModelProperty("商品id")
    private Long itemId;
    @ApiModelProperty("商品购买数量")
    private Integer num;

    public OrderDetailDTO() {
    }

    public Long getItemId() {
        return this.itemId;
    }

    public Integer getNum() {
        return this.num;
    }

    public OrderDetailDTO setItemId(Long itemId) {
        this.itemId = itemId;
        return this;
    }

    public OrderDetailDTO setNum(Integer num) {
        this.num = num;
        return this;
    }

    public boolean equals(final Object o) {
        if (o == this) return true;
        if (!(o instanceof OrderDetailDTO)) return false;
        final OrderDetailDTO other = (OrderDetailDTO) o;
        if (!other.canEqual((Object) this)) return false;
        final Object this$itemId = this.getItemId();
        final Object other$itemId = other.getItemId();
        if (this$itemId == null ? other$itemId != null : !this$itemId.equals(other$itemId)) return false;
        final Object this$num = this.getNum();
        final Object other$num = other.getNum();
        if (this$num == null ? other$num != null : !this$num.equals(other$num)) return false;
        return true;
    }

    protected boolean canEqual(final Object other) {
        return other instanceof OrderDetailDTO;
    }

    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $itemId = this.getItemId();
        result = result * PRIME + ($itemId == null ? 43 : $itemId.hashCode());
        final Object $num = this.getNum();
        result = result * PRIME + ($num == null ? 43 : $num.hashCode());
        return result;
    }

    public String toString() {
        return "OrderDetailDTO(itemId=" + this.getItemId() + ", num=" + this.getNum() + ")";
    }
}
