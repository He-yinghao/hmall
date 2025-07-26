package com.hmall.pay.domain.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 支付订单
 * </p>
 */
@Accessors(chain = true)
@TableName("pay_order")
public class PayOrder implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 业务订单号
     */
    private Long bizOrderNo;

    /**
     * 支付单号
     */
    private Long payOrderNo;

    /**
     * 支付用户id
     */
    private Long bizUserId;

    /**
     * 支付渠道编码
     */
    private String payChannelCode;

    /**
     * 支付金额，单位分
     */
    private Integer amount;

    /**
     * 支付类型，1：h5,2:小程序，3：公众号，4：扫码，5：余额支付
     */
    private Integer payType;

    /**
     * 支付状态，0：待提交，1:待支付，2：支付超时或取消，3：支付成功
     */
    private Integer status;

    /**
     * 拓展字段，用于传递不同渠道单独处理的字段
     */
    private String expandJson;

    /**
     * 第三方返回业务码
     */
    private String resultCode;

    /**
     * 第三方返回提示信息
     */
    private String resultMsg;

    /**
     * 支付成功时间
     */
    private LocalDateTime paySuccessTime;

    /**
     * 支付超时时间
     */
    private LocalDateTime payOverTime;

    /**
     * 支付二维码链接
     */
    private String qrCodeUrl;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;

    /**
     * 创建人
     */
    private Long creater;

    /**
     * 更新人
     */
    private Long updater;

    /**
     * 逻辑删除
     */
    private Boolean isDelete;

    public PayOrder() {
    }


    public Long getId() {
        return this.id;
    }

    public Long getBizOrderNo() {
        return this.bizOrderNo;
    }

    public Long getPayOrderNo() {
        return this.payOrderNo;
    }

    public Long getBizUserId() {
        return this.bizUserId;
    }

    public String getPayChannelCode() {
        return this.payChannelCode;
    }

    public Integer getAmount() {
        return this.amount;
    }

    public Integer getPayType() {
        return this.payType;
    }

    public Integer getStatus() {
        return this.status;
    }

    public String getExpandJson() {
        return this.expandJson;
    }

    public String getResultCode() {
        return this.resultCode;
    }

    public String getResultMsg() {
        return this.resultMsg;
    }

    public LocalDateTime getPaySuccessTime() {
        return this.paySuccessTime;
    }

    public LocalDateTime getPayOverTime() {
        return this.payOverTime;
    }

    public String getQrCodeUrl() {
        return this.qrCodeUrl;
    }

    public LocalDateTime getCreateTime() {
        return this.createTime;
    }

    public LocalDateTime getUpdateTime() {
        return this.updateTime;
    }

    public Long getCreater() {
        return this.creater;
    }

    public Long getUpdater() {
        return this.updater;
    }

    public Boolean getIsDelete() {
        return this.isDelete;
    }

    public PayOrder setId(Long id) {
        this.id = id;
        return this;
    }

    public PayOrder setBizOrderNo(Long bizOrderNo) {
        this.bizOrderNo = bizOrderNo;
        return this;
    }

    public PayOrder setPayOrderNo(Long payOrderNo) {
        this.payOrderNo = payOrderNo;
        return this;
    }

    public PayOrder setBizUserId(Long bizUserId) {
        this.bizUserId = bizUserId;
        return this;
    }

    public PayOrder setPayChannelCode(String payChannelCode) {
        this.payChannelCode = payChannelCode;
        return this;
    }

    public PayOrder setAmount(Integer amount) {
        this.amount = amount;
        return this;
    }

    public PayOrder setPayType(Integer payType) {
        this.payType = payType;
        return this;
    }

    public PayOrder setStatus(Integer status) {
        this.status = status;
        return this;
    }

    public PayOrder setExpandJson(String expandJson) {
        this.expandJson = expandJson;
        return this;
    }

    public PayOrder setResultCode(String resultCode) {
        this.resultCode = resultCode;
        return this;
    }

    public PayOrder setResultMsg(String resultMsg) {
        this.resultMsg = resultMsg;
        return this;
    }

    public PayOrder setPaySuccessTime(LocalDateTime paySuccessTime) {
        this.paySuccessTime = paySuccessTime;
        return this;
    }

    public PayOrder setPayOverTime(LocalDateTime payOverTime) {
        this.payOverTime = payOverTime;
        return this;
    }

    public PayOrder setQrCodeUrl(String qrCodeUrl) {
        this.qrCodeUrl = qrCodeUrl;
        return this;
    }

    public PayOrder setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
        return this;
    }

    public PayOrder setUpdateTime(LocalDateTime updateTime) {
        this.updateTime = updateTime;
        return this;
    }

    public PayOrder setCreater(Long creater) {
        this.creater = creater;
        return this;
    }

    public PayOrder setUpdater(Long updater) {
        this.updater = updater;
        return this;
    }

    public PayOrder setIsDelete(Boolean isDelete) {
        this.isDelete = isDelete;
        return this;
    }

    public String toString() {
        return "PayOrder(id=" + this.getId() + ", bizOrderNo=" + this.getBizOrderNo() + ", payOrderNo=" + this.getPayOrderNo() + ", bizUserId=" + this.getBizUserId() + ", payChannelCode=" + this.getPayChannelCode() + ", amount=" + this.getAmount() + ", payType=" + this.getPayType() + ", status=" + this.getStatus() + ", expandJson=" + this.getExpandJson() + ", resultCode=" + this.getResultCode() + ", resultMsg=" + this.getResultMsg() + ", paySuccessTime=" + this.getPaySuccessTime() + ", payOverTime=" + this.getPayOverTime() + ", qrCodeUrl=" + this.getQrCodeUrl() + ", createTime=" + this.getCreateTime() + ", updateTime=" + this.getUpdateTime() + ", creater=" + this.getCreater() + ", updater=" + this.getUpdater() + ", isDelete=" + this.getIsDelete() + ")";
    }

    public boolean equals(final Object o) {
        if (o == this) return true;
        if (!(o instanceof PayOrder)) return false;
        final PayOrder other = (PayOrder) o;
        if (!other.canEqual((Object) this)) return false;
        final Object this$id = this.getId();
        final Object other$id = other.getId();
        if (this$id == null ? other$id != null : !this$id.equals(other$id)) return false;
        final Object this$bizOrderNo = this.getBizOrderNo();
        final Object other$bizOrderNo = other.getBizOrderNo();
        if (this$bizOrderNo == null ? other$bizOrderNo != null : !this$bizOrderNo.equals(other$bizOrderNo))
            return false;
        final Object this$payOrderNo = this.getPayOrderNo();
        final Object other$payOrderNo = other.getPayOrderNo();
        if (this$payOrderNo == null ? other$payOrderNo != null : !this$payOrderNo.equals(other$payOrderNo))
            return false;
        final Object this$bizUserId = this.getBizUserId();
        final Object other$bizUserId = other.getBizUserId();
        if (this$bizUserId == null ? other$bizUserId != null : !this$bizUserId.equals(other$bizUserId)) return false;
        final Object this$payChannelCode = this.getPayChannelCode();
        final Object other$payChannelCode = other.getPayChannelCode();
        if (this$payChannelCode == null ? other$payChannelCode != null : !this$payChannelCode.equals(other$payChannelCode))
            return false;
        final Object this$amount = this.getAmount();
        final Object other$amount = other.getAmount();
        if (this$amount == null ? other$amount != null : !this$amount.equals(other$amount)) return false;
        final Object this$payType = this.getPayType();
        final Object other$payType = other.getPayType();
        if (this$payType == null ? other$payType != null : !this$payType.equals(other$payType)) return false;
        final Object this$status = this.getStatus();
        final Object other$status = other.getStatus();
        if (this$status == null ? other$status != null : !this$status.equals(other$status)) return false;
        final Object this$expandJson = this.getExpandJson();
        final Object other$expandJson = other.getExpandJson();
        if (this$expandJson == null ? other$expandJson != null : !this$expandJson.equals(other$expandJson))
            return false;
        final Object this$resultCode = this.getResultCode();
        final Object other$resultCode = other.getResultCode();
        if (this$resultCode == null ? other$resultCode != null : !this$resultCode.equals(other$resultCode))
            return false;
        final Object this$resultMsg = this.getResultMsg();
        final Object other$resultMsg = other.getResultMsg();
        if (this$resultMsg == null ? other$resultMsg != null : !this$resultMsg.equals(other$resultMsg)) return false;
        final Object this$paySuccessTime = this.getPaySuccessTime();
        final Object other$paySuccessTime = other.getPaySuccessTime();
        if (this$paySuccessTime == null ? other$paySuccessTime != null : !this$paySuccessTime.equals(other$paySuccessTime))
            return false;
        final Object this$payOverTime = this.getPayOverTime();
        final Object other$payOverTime = other.getPayOverTime();
        if (this$payOverTime == null ? other$payOverTime != null : !this$payOverTime.equals(other$payOverTime))
            return false;
        final Object this$qrCodeUrl = this.getQrCodeUrl();
        final Object other$qrCodeUrl = other.getQrCodeUrl();
        if (this$qrCodeUrl == null ? other$qrCodeUrl != null : !this$qrCodeUrl.equals(other$qrCodeUrl)) return false;
        final Object this$createTime = this.getCreateTime();
        final Object other$createTime = other.getCreateTime();
        if (this$createTime == null ? other$createTime != null : !this$createTime.equals(other$createTime))
            return false;
        final Object this$updateTime = this.getUpdateTime();
        final Object other$updateTime = other.getUpdateTime();
        if (this$updateTime == null ? other$updateTime != null : !this$updateTime.equals(other$updateTime))
            return false;
        final Object this$creater = this.getCreater();
        final Object other$creater = other.getCreater();
        if (this$creater == null ? other$creater != null : !this$creater.equals(other$creater)) return false;
        final Object this$updater = this.getUpdater();
        final Object other$updater = other.getUpdater();
        if (this$updater == null ? other$updater != null : !this$updater.equals(other$updater)) return false;
        final Object this$isDelete = this.getIsDelete();
        final Object other$isDelete = other.getIsDelete();
        if (this$isDelete == null ? other$isDelete != null : !this$isDelete.equals(other$isDelete)) return false;
        return true;
    }

    protected boolean canEqual(final Object other) {
        return other instanceof PayOrder;
    }

    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $id = this.getId();
        result = result * PRIME + ($id == null ? 43 : $id.hashCode());
        final Object $bizOrderNo = this.getBizOrderNo();
        result = result * PRIME + ($bizOrderNo == null ? 43 : $bizOrderNo.hashCode());
        final Object $payOrderNo = this.getPayOrderNo();
        result = result * PRIME + ($payOrderNo == null ? 43 : $payOrderNo.hashCode());
        final Object $bizUserId = this.getBizUserId();
        result = result * PRIME + ($bizUserId == null ? 43 : $bizUserId.hashCode());
        final Object $payChannelCode = this.getPayChannelCode();
        result = result * PRIME + ($payChannelCode == null ? 43 : $payChannelCode.hashCode());
        final Object $amount = this.getAmount();
        result = result * PRIME + ($amount == null ? 43 : $amount.hashCode());
        final Object $payType = this.getPayType();
        result = result * PRIME + ($payType == null ? 43 : $payType.hashCode());
        final Object $status = this.getStatus();
        result = result * PRIME + ($status == null ? 43 : $status.hashCode());
        final Object $expandJson = this.getExpandJson();
        result = result * PRIME + ($expandJson == null ? 43 : $expandJson.hashCode());
        final Object $resultCode = this.getResultCode();
        result = result * PRIME + ($resultCode == null ? 43 : $resultCode.hashCode());
        final Object $resultMsg = this.getResultMsg();
        result = result * PRIME + ($resultMsg == null ? 43 : $resultMsg.hashCode());
        final Object $paySuccessTime = this.getPaySuccessTime();
        result = result * PRIME + ($paySuccessTime == null ? 43 : $paySuccessTime.hashCode());
        final Object $payOverTime = this.getPayOverTime();
        result = result * PRIME + ($payOverTime == null ? 43 : $payOverTime.hashCode());
        final Object $qrCodeUrl = this.getQrCodeUrl();
        result = result * PRIME + ($qrCodeUrl == null ? 43 : $qrCodeUrl.hashCode());
        final Object $createTime = this.getCreateTime();
        result = result * PRIME + ($createTime == null ? 43 : $createTime.hashCode());
        final Object $updateTime = this.getUpdateTime();
        result = result * PRIME + ($updateTime == null ? 43 : $updateTime.hashCode());
        final Object $creater = this.getCreater();
        result = result * PRIME + ($creater == null ? 43 : $creater.hashCode());
        final Object $updater = this.getUpdater();
        result = result * PRIME + ($updater == null ? 43 : $updater.hashCode());
        final Object $isDelete = this.getIsDelete();
        result = result * PRIME + ($isDelete == null ? 43 : $isDelete.hashCode());
        return result;
    }
}
