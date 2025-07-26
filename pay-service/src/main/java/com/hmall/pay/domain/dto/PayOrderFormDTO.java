package com.hmall.pay.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotNull;

@ApiModel(description = "支付确认表单实体")
public class PayOrderFormDTO {
    @ApiModelProperty("支付订单id不能为空")
    @NotNull(message = "支付订单id不能为空")
    private Long id;
    @ApiModelProperty("支付密码")
    @NotNull(message = "支付密码")
    private String pw;

    PayOrderFormDTO(@NotNull(message = "支付订单id不能为空") Long id, @NotNull(message = "支付密码") String pw) {
        this.id = id;
        this.pw = pw;
    }

    public static PayOrderFormDTOBuilder builder() {
        return new PayOrderFormDTOBuilder();
    }

    public @NotNull(message = "支付订单id不能为空") Long getId() {
        return this.id;
    }

    public @NotNull(message = "支付密码") String getPw() {
        return this.pw;
    }

    public void setId(@NotNull(message = "支付订单id不能为空") Long id) {
        this.id = id;
    }

    public void setPw(@NotNull(message = "支付密码") String pw) {
        this.pw = pw;
    }

    public boolean equals(final Object o) {
        if (o == this) return true;
        if (!(o instanceof PayOrderFormDTO)) return false;
        final PayOrderFormDTO other = (PayOrderFormDTO) o;
        if (!other.canEqual((Object) this)) return false;
        final Object this$id = this.getId();
        final Object other$id = other.getId();
        if (this$id == null ? other$id != null : !this$id.equals(other$id)) return false;
        final Object this$pw = this.getPw();
        final Object other$pw = other.getPw();
        if (this$pw == null ? other$pw != null : !this$pw.equals(other$pw)) return false;
        return true;
    }

    protected boolean canEqual(final Object other) {
        return other instanceof PayOrderFormDTO;
    }

    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $id = this.getId();
        result = result * PRIME + ($id == null ? 43 : $id.hashCode());
        final Object $pw = this.getPw();
        result = result * PRIME + ($pw == null ? 43 : $pw.hashCode());
        return result;
    }

    public String toString() {
        return "PayOrderFormDTO(id=" + this.getId() + ", pw=" + this.getPw() + ")";
    }

    public static class PayOrderFormDTOBuilder {
        private @NotNull(message = "支付订单id不能为空") Long id;
        private @NotNull(message = "支付密码") String pw;

        PayOrderFormDTOBuilder() {
        }

        public PayOrderFormDTOBuilder id(@NotNull(message = "支付订单id不能为空") Long id) {
            this.id = id;
            return this;
        }

        public PayOrderFormDTOBuilder pw(@NotNull(message = "支付密码") String pw) {
            this.pw = pw;
            return this;
        }

        public PayOrderFormDTO build() {
            return new PayOrderFormDTO(this.id, this.pw);
        }

        public String toString() {
            return "PayOrderFormDTO.PayOrderFormDTOBuilder(id=" + this.id + ", pw=" + this.pw + ")";
        }
    }
}