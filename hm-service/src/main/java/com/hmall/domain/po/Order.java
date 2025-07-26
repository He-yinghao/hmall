package com.hmall.domain.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 *
 * </p>
 *
 * @author 虎哥
 * @since 2023-05-05
 */
@Accessors(chain = true)
@TableName("`order`")
public class Order implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 订单id
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 总金额，单位为分
     */
    private Integer totalFee;

    /**
     * 支付类型，1、支付宝，2、微信，3、扣减余额
     */
    private Integer paymentType;

    /**
     * 用户id
     */
    private Long userId;

    /**
     * 订单的状态，1、未付款 2、已付款,未发货 3、已发货,未确认 4、确认收货，交易成功 5、交易取消，订单关闭 6、交易结束，已评价
     */
    private Integer status;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 支付时间
     */
    private LocalDateTime payTime;

    /**
     * 发货时间
     */
    private LocalDateTime consignTime;

    /**
     * 交易完成时间
     */
    private LocalDateTime endTime;

    /**
     * 交易关闭时间
     */
    private LocalDateTime closeTime;

    /**
     * 评价时间
     */
    private LocalDateTime commentTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;

    public Order() {
    }


    public Long getId() {
        return this.id;
    }

    public Integer getTotalFee() {
        return this.totalFee;
    }

    public Integer getPaymentType() {
        return this.paymentType;
    }

    public Long getUserId() {
        return this.userId;
    }

    public Integer getStatus() {
        return this.status;
    }

    public LocalDateTime getCreateTime() {
        return this.createTime;
    }

    public LocalDateTime getPayTime() {
        return this.payTime;
    }

    public LocalDateTime getConsignTime() {
        return this.consignTime;
    }

    public LocalDateTime getEndTime() {
        return this.endTime;
    }

    public LocalDateTime getCloseTime() {
        return this.closeTime;
    }

    public LocalDateTime getCommentTime() {
        return this.commentTime;
    }

    public LocalDateTime getUpdateTime() {
        return this.updateTime;
    }

    public Order setId(Long id) {
        this.id = id;
        return this;
    }

    public Order setTotalFee(Integer totalFee) {
        this.totalFee = totalFee;
        return this;
    }

    public Order setPaymentType(Integer paymentType) {
        this.paymentType = paymentType;
        return this;
    }

    public Order setUserId(Long userId) {
        this.userId = userId;
        return this;
    }

    public Order setStatus(Integer status) {
        this.status = status;
        return this;
    }

    public Order setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
        return this;
    }

    public Order setPayTime(LocalDateTime payTime) {
        this.payTime = payTime;
        return this;
    }

    public Order setConsignTime(LocalDateTime consignTime) {
        this.consignTime = consignTime;
        return this;
    }

    public Order setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
        return this;
    }

    public Order setCloseTime(LocalDateTime closeTime) {
        this.closeTime = closeTime;
        return this;
    }

    public Order setCommentTime(LocalDateTime commentTime) {
        this.commentTime = commentTime;
        return this;
    }

    public Order setUpdateTime(LocalDateTime updateTime) {
        this.updateTime = updateTime;
        return this;
    }

    public String toString() {
        return "Order(id=" + this.getId() + ", totalFee=" + this.getTotalFee() + ", paymentType=" + this.getPaymentType() + ", userId=" + this.getUserId() + ", status=" + this.getStatus() + ", createTime=" + this.getCreateTime() + ", payTime=" + this.getPayTime() + ", consignTime=" + this.getConsignTime() + ", endTime=" + this.getEndTime() + ", closeTime=" + this.getCloseTime() + ", commentTime=" + this.getCommentTime() + ", updateTime=" + this.getUpdateTime() + ")";
    }

    public boolean equals(final Object o) {
        if (o == this) return true;
        if (!(o instanceof Order)) return false;
        final Order other = (Order) o;
        if (!other.canEqual((Object) this)) return false;
        final Object this$id = this.getId();
        final Object other$id = other.getId();
        if (this$id == null ? other$id != null : !this$id.equals(other$id)) return false;
        final Object this$totalFee = this.getTotalFee();
        final Object other$totalFee = other.getTotalFee();
        if (this$totalFee == null ? other$totalFee != null : !this$totalFee.equals(other$totalFee)) return false;
        final Object this$paymentType = this.getPaymentType();
        final Object other$paymentType = other.getPaymentType();
        if (this$paymentType == null ? other$paymentType != null : !this$paymentType.equals(other$paymentType))
            return false;
        final Object this$userId = this.getUserId();
        final Object other$userId = other.getUserId();
        if (this$userId == null ? other$userId != null : !this$userId.equals(other$userId)) return false;
        final Object this$status = this.getStatus();
        final Object other$status = other.getStatus();
        if (this$status == null ? other$status != null : !this$status.equals(other$status)) return false;
        final Object this$createTime = this.getCreateTime();
        final Object other$createTime = other.getCreateTime();
        if (this$createTime == null ? other$createTime != null : !this$createTime.equals(other$createTime))
            return false;
        final Object this$payTime = this.getPayTime();
        final Object other$payTime = other.getPayTime();
        if (this$payTime == null ? other$payTime != null : !this$payTime.equals(other$payTime)) return false;
        final Object this$consignTime = this.getConsignTime();
        final Object other$consignTime = other.getConsignTime();
        if (this$consignTime == null ? other$consignTime != null : !this$consignTime.equals(other$consignTime))
            return false;
        final Object this$endTime = this.getEndTime();
        final Object other$endTime = other.getEndTime();
        if (this$endTime == null ? other$endTime != null : !this$endTime.equals(other$endTime)) return false;
        final Object this$closeTime = this.getCloseTime();
        final Object other$closeTime = other.getCloseTime();
        if (this$closeTime == null ? other$closeTime != null : !this$closeTime.equals(other$closeTime)) return false;
        final Object this$commentTime = this.getCommentTime();
        final Object other$commentTime = other.getCommentTime();
        if (this$commentTime == null ? other$commentTime != null : !this$commentTime.equals(other$commentTime))
            return false;
        final Object this$updateTime = this.getUpdateTime();
        final Object other$updateTime = other.getUpdateTime();
        if (this$updateTime == null ? other$updateTime != null : !this$updateTime.equals(other$updateTime))
            return false;
        return true;
    }

    protected boolean canEqual(final Object other) {
        return other instanceof Order;
    }

    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $id = this.getId();
        result = result * PRIME + ($id == null ? 43 : $id.hashCode());
        final Object $totalFee = this.getTotalFee();
        result = result * PRIME + ($totalFee == null ? 43 : $totalFee.hashCode());
        final Object $paymentType = this.getPaymentType();
        result = result * PRIME + ($paymentType == null ? 43 : $paymentType.hashCode());
        final Object $userId = this.getUserId();
        result = result * PRIME + ($userId == null ? 43 : $userId.hashCode());
        final Object $status = this.getStatus();
        result = result * PRIME + ($status == null ? 43 : $status.hashCode());
        final Object $createTime = this.getCreateTime();
        result = result * PRIME + ($createTime == null ? 43 : $createTime.hashCode());
        final Object $payTime = this.getPayTime();
        result = result * PRIME + ($payTime == null ? 43 : $payTime.hashCode());
        final Object $consignTime = this.getConsignTime();
        result = result * PRIME + ($consignTime == null ? 43 : $consignTime.hashCode());
        final Object $endTime = this.getEndTime();
        result = result * PRIME + ($endTime == null ? 43 : $endTime.hashCode());
        final Object $closeTime = this.getCloseTime();
        result = result * PRIME + ($closeTime == null ? 43 : $closeTime.hashCode());
        final Object $commentTime = this.getCommentTime();
        result = result * PRIME + ($commentTime == null ? 43 : $commentTime.hashCode());
        final Object $updateTime = this.getUpdateTime();
        result = result * PRIME + ($updateTime == null ? 43 : $updateTime.hashCode());
        return result;
    }
}
