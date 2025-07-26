package com.hmall.pay.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;

@ApiModel(description = "支付下单表单实体")
public class PayApplyDTO {
    @ApiModelProperty("业务订单id不能为空")
    @NotNull(message = "业务订单id不能为空")
    private Long bizOrderNo;
    @ApiModelProperty("支付金额必须为正数")
    @Min(value = 1, message = "支付金额必须为正数")
    private Integer amount;
    @ApiModelProperty("支付渠道编码不能为空")
    @NotNull(message = "支付渠道编码不能为空")
    private String payChannelCode;
    @ApiModelProperty("支付方式不能为空")
    @NotNull(message = "支付方式不能为空")
    private Integer payType;
    @ApiModelProperty("订单中的商品信息不能为空")
    @NotNull(message = "订单中的商品信息不能为空")
    private String orderInfo;

    PayApplyDTO(@NotNull(message = "业务订单id不能为空") Long bizOrderNo, @Min(value = 1, message = "支付金额必须为正数") Integer amount, @NotNull(message = "支付渠道编码不能为空") String payChannelCode, @NotNull(message = "支付方式不能为空") Integer payType, @NotNull(message = "订单中的商品信息不能为空") String orderInfo) {
        this.bizOrderNo = bizOrderNo;
        this.amount = amount;
        this.payChannelCode = payChannelCode;
        this.payType = payType;
        this.orderInfo = orderInfo;
    }

    public static PayApplyDTOBuilder builder() {
        return new PayApplyDTOBuilder();
    }

    public @NotNull(message = "业务订单id不能为空") Long getBizOrderNo() {
        return this.bizOrderNo;
    }

    public @Min(value = 1, message = "支付金额必须为正数") Integer getAmount() {
        return this.amount;
    }

    public @NotNull(message = "支付渠道编码不能为空") String getPayChannelCode() {
        return this.payChannelCode;
    }

    public @NotNull(message = "支付方式不能为空") Integer getPayType() {
        return this.payType;
    }

    public @NotNull(message = "订单中的商品信息不能为空") String getOrderInfo() {
        return this.orderInfo;
    }

    public void setBizOrderNo(@NotNull(message = "业务订单id不能为空") Long bizOrderNo) {
        this.bizOrderNo = bizOrderNo;
    }

    public void setAmount(@Min(value = 1, message = "支付金额必须为正数") Integer amount) {
        this.amount = amount;
    }

    public void setPayChannelCode(@NotNull(message = "支付渠道编码不能为空") String payChannelCode) {
        this.payChannelCode = payChannelCode;
    }

    public void setPayType(@NotNull(message = "支付方式不能为空") Integer payType) {
        this.payType = payType;
    }

    public void setOrderInfo(@NotNull(message = "订单中的商品信息不能为空") String orderInfo) {
        this.orderInfo = orderInfo;
    }

    public boolean equals(final Object o) {
        if (o == this) return true;
        if (!(o instanceof PayApplyDTO)) return false;
        final PayApplyDTO other = (PayApplyDTO) o;
        if (!other.canEqual((Object) this)) return false;
        final Object this$bizOrderNo = this.getBizOrderNo();
        final Object other$bizOrderNo = other.getBizOrderNo();
        if (this$bizOrderNo == null ? other$bizOrderNo != null : !this$bizOrderNo.equals(other$bizOrderNo))
            return false;
        final Object this$amount = this.getAmount();
        final Object other$amount = other.getAmount();
        if (this$amount == null ? other$amount != null : !this$amount.equals(other$amount)) return false;
        final Object this$payChannelCode = this.getPayChannelCode();
        final Object other$payChannelCode = other.getPayChannelCode();
        if (this$payChannelCode == null ? other$payChannelCode != null : !this$payChannelCode.equals(other$payChannelCode))
            return false;
        final Object this$payType = this.getPayType();
        final Object other$payType = other.getPayType();
        if (this$payType == null ? other$payType != null : !this$payType.equals(other$payType)) return false;
        final Object this$orderInfo = this.getOrderInfo();
        final Object other$orderInfo = other.getOrderInfo();
        if (this$orderInfo == null ? other$orderInfo != null : !this$orderInfo.equals(other$orderInfo)) return false;
        return true;
    }

    protected boolean canEqual(final Object other) {
        return other instanceof PayApplyDTO;
    }

    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $bizOrderNo = this.getBizOrderNo();
        result = result * PRIME + ($bizOrderNo == null ? 43 : $bizOrderNo.hashCode());
        final Object $amount = this.getAmount();
        result = result * PRIME + ($amount == null ? 43 : $amount.hashCode());
        final Object $payChannelCode = this.getPayChannelCode();
        result = result * PRIME + ($payChannelCode == null ? 43 : $payChannelCode.hashCode());
        final Object $payType = this.getPayType();
        result = result * PRIME + ($payType == null ? 43 : $payType.hashCode());
        final Object $orderInfo = this.getOrderInfo();
        result = result * PRIME + ($orderInfo == null ? 43 : $orderInfo.hashCode());
        return result;
    }

    public String toString() {
        return "PayApplyDTO(bizOrderNo=" + this.getBizOrderNo() + ", amount=" + this.getAmount() + ", payChannelCode=" + this.getPayChannelCode() + ", payType=" + this.getPayType() + ", orderInfo=" + this.getOrderInfo() + ")";
    }

    public static class PayApplyDTOBuilder {
        private @NotNull(message = "业务订单id不能为空") Long bizOrderNo;
        private @Min(value = 1, message = "支付金额必须为正数") Integer amount;
        private @NotNull(message = "支付渠道编码不能为空") String payChannelCode;
        private @NotNull(message = "支付方式不能为空") Integer payType;
        private @NotNull(message = "订单中的商品信息不能为空") String orderInfo;

        PayApplyDTOBuilder() {
        }

        public PayApplyDTOBuilder bizOrderNo(@NotNull(message = "业务订单id不能为空") Long bizOrderNo) {
            this.bizOrderNo = bizOrderNo;
            return this;
        }

        public PayApplyDTOBuilder amount(@Min(value = 1, message = "支付金额必须为正数") Integer amount) {
            this.amount = amount;
            return this;
        }

        public PayApplyDTOBuilder payChannelCode(@NotNull(message = "支付渠道编码不能为空") String payChannelCode) {
            this.payChannelCode = payChannelCode;
            return this;
        }

        public PayApplyDTOBuilder payType(@NotNull(message = "支付方式不能为空") Integer payType) {
            this.payType = payType;
            return this;
        }

        public PayApplyDTOBuilder orderInfo(@NotNull(message = "订单中的商品信息不能为空") String orderInfo) {
            this.orderInfo = orderInfo;
            return this;
        }

        public PayApplyDTO build() {
            return new PayApplyDTO(this.bizOrderNo, this.amount, this.payChannelCode, this.payType, this.orderInfo);
        }

        public String toString() {
            return "PayApplyDTO.PayApplyDTOBuilder(bizOrderNo=" + this.bizOrderNo + ", amount=" + this.amount + ", payChannelCode=" + this.payChannelCode + ", payType=" + this.payType + ", orderInfo=" + this.orderInfo + ")";
        }
    }
}