package com.hmall.trade.domain.dto;

import com.hmall.api.dto.OrderDetailDTO;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;
import java.util.Objects;

@Data
@ApiModel(description = "交易下单表单实体")
public class OrderFormDTO {
    @ApiModelProperty("收货地址id")
    private Long addressId;
    @ApiModelProperty("支付类型")
    private Integer paymentType;
    @ApiModelProperty("下单商品列表")
    private List<OrderDetailDTO> details;

    public OrderFormDTO() {
    }

    public boolean equals(final Object o) {
        if (o == this) return true;
        if (!(o instanceof OrderFormDTO)) return false;
        final OrderFormDTO other = (OrderFormDTO) o;
        if (!other.canEqual((Object) this)) return false;
        final Object this$addressId = this.getAddressId();
        final Object other$addressId = other.getAddressId();
        if (!Objects.equals(this$addressId, other$addressId)) return false;
        final Object this$paymentType = this.getPaymentType();
        final Object other$paymentType = other.getPaymentType();
        if (!Objects.equals(this$paymentType, other$paymentType))
            return false;
        final Object this$details = this.getDetails();
        final Object other$details = other.getDetails();
        return Objects.equals(this$details, other$details);
    }

    protected boolean canEqual(final Object other) {
        return other instanceof OrderFormDTO;
    }

    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $addressId = this.getAddressId();
        result = result * PRIME + ($addressId == null ? 43 : $addressId.hashCode());
        final Object $paymentType = this.getPaymentType();
        result = result * PRIME + ($paymentType == null ? 43 : $paymentType.hashCode());
        final Object $details = this.getDetails();
        result = result * PRIME + ($details == null ? 43 : $details.hashCode());
        return result;
    }

    public String toString() {
        return "OrderFormDTO(addressId=" + this.getAddressId() + ", paymentType=" + this.getPaymentType() + ", details=" + this.getDetails() + ")";
    }
}
