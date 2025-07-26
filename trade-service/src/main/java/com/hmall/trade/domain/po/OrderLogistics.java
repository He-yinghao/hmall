package com.hmall.trade.domain.po;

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
@TableName("order_logistics")
public class OrderLogistics implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 订单id，与订单表一对一
     */
    @TableId(value = "order_id", type = IdType.INPUT)
    private Long orderId;

    /**
     * 物流单号
     */
    private String logisticsNumber;

    /**
     * 物流公司名称
     */
    private String logisticsCompany;

    /**
     * 收件人
     */
    private String contact;

    /**
     * 收件人手机号码
     */
    private String mobile;

    /**
     * 省
     */
    private String province;

    /**
     * 市
     */
    private String city;

    /**
     * 区
     */
    private String town;

    /**
     * 街道
     */
    private String street;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;

    public OrderLogistics() {
    }


    public Long getOrderId() {
        return this.orderId;
    }

    public String getLogisticsNumber() {
        return this.logisticsNumber;
    }

    public String getLogisticsCompany() {
        return this.logisticsCompany;
    }

    public String getContact() {
        return this.contact;
    }

    public String getMobile() {
        return this.mobile;
    }

    public String getProvince() {
        return this.province;
    }

    public String getCity() {
        return this.city;
    }

    public String getTown() {
        return this.town;
    }

    public String getStreet() {
        return this.street;
    }

    public LocalDateTime getCreateTime() {
        return this.createTime;
    }

    public LocalDateTime getUpdateTime() {
        return this.updateTime;
    }

    public OrderLogistics setOrderId(Long orderId) {
        this.orderId = orderId;
        return this;
    }

    public OrderLogistics setLogisticsNumber(String logisticsNumber) {
        this.logisticsNumber = logisticsNumber;
        return this;
    }

    public OrderLogistics setLogisticsCompany(String logisticsCompany) {
        this.logisticsCompany = logisticsCompany;
        return this;
    }

    public OrderLogistics setContact(String contact) {
        this.contact = contact;
        return this;
    }

    public OrderLogistics setMobile(String mobile) {
        this.mobile = mobile;
        return this;
    }

    public OrderLogistics setProvince(String province) {
        this.province = province;
        return this;
    }

    public OrderLogistics setCity(String city) {
        this.city = city;
        return this;
    }

    public OrderLogistics setTown(String town) {
        this.town = town;
        return this;
    }

    public OrderLogistics setStreet(String street) {
        this.street = street;
        return this;
    }

    public OrderLogistics setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
        return this;
    }

    public OrderLogistics setUpdateTime(LocalDateTime updateTime) {
        this.updateTime = updateTime;
        return this;
    }

    public String toString() {
        return "OrderLogistics(orderId=" + this.getOrderId() + ", logisticsNumber=" + this.getLogisticsNumber() + ", logisticsCompany=" + this.getLogisticsCompany() + ", contact=" + this.getContact() + ", mobile=" + this.getMobile() + ", province=" + this.getProvince() + ", city=" + this.getCity() + ", town=" + this.getTown() + ", street=" + this.getStreet() + ", createTime=" + this.getCreateTime() + ", updateTime=" + this.getUpdateTime() + ")";
    }

    public boolean equals(final Object o) {
        if (o == this) return true;
        if (!(o instanceof OrderLogistics)) return false;
        final OrderLogistics other = (OrderLogistics) o;
        if (!other.canEqual((Object) this)) return false;
        final Object this$orderId = this.getOrderId();
        final Object other$orderId = other.getOrderId();
        if (this$orderId == null ? other$orderId != null : !this$orderId.equals(other$orderId)) return false;
        final Object this$logisticsNumber = this.getLogisticsNumber();
        final Object other$logisticsNumber = other.getLogisticsNumber();
        if (this$logisticsNumber == null ? other$logisticsNumber != null : !this$logisticsNumber.equals(other$logisticsNumber))
            return false;
        final Object this$logisticsCompany = this.getLogisticsCompany();
        final Object other$logisticsCompany = other.getLogisticsCompany();
        if (this$logisticsCompany == null ? other$logisticsCompany != null : !this$logisticsCompany.equals(other$logisticsCompany))
            return false;
        final Object this$contact = this.getContact();
        final Object other$contact = other.getContact();
        if (this$contact == null ? other$contact != null : !this$contact.equals(other$contact)) return false;
        final Object this$mobile = this.getMobile();
        final Object other$mobile = other.getMobile();
        if (this$mobile == null ? other$mobile != null : !this$mobile.equals(other$mobile)) return false;
        final Object this$province = this.getProvince();
        final Object other$province = other.getProvince();
        if (this$province == null ? other$province != null : !this$province.equals(other$province)) return false;
        final Object this$city = this.getCity();
        final Object other$city = other.getCity();
        if (this$city == null ? other$city != null : !this$city.equals(other$city)) return false;
        final Object this$town = this.getTown();
        final Object other$town = other.getTown();
        if (this$town == null ? other$town != null : !this$town.equals(other$town)) return false;
        final Object this$street = this.getStreet();
        final Object other$street = other.getStreet();
        if (this$street == null ? other$street != null : !this$street.equals(other$street)) return false;
        final Object this$createTime = this.getCreateTime();
        final Object other$createTime = other.getCreateTime();
        if (this$createTime == null ? other$createTime != null : !this$createTime.equals(other$createTime))
            return false;
        final Object this$updateTime = this.getUpdateTime();
        final Object other$updateTime = other.getUpdateTime();
        if (this$updateTime == null ? other$updateTime != null : !this$updateTime.equals(other$updateTime))
            return false;
        return true;
    }

    protected boolean canEqual(final Object other) {
        return other instanceof OrderLogistics;
    }

    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $orderId = this.getOrderId();
        result = result * PRIME + ($orderId == null ? 43 : $orderId.hashCode());
        final Object $logisticsNumber = this.getLogisticsNumber();
        result = result * PRIME + ($logisticsNumber == null ? 43 : $logisticsNumber.hashCode());
        final Object $logisticsCompany = this.getLogisticsCompany();
        result = result * PRIME + ($logisticsCompany == null ? 43 : $logisticsCompany.hashCode());
        final Object $contact = this.getContact();
        result = result * PRIME + ($contact == null ? 43 : $contact.hashCode());
        final Object $mobile = this.getMobile();
        result = result * PRIME + ($mobile == null ? 43 : $mobile.hashCode());
        final Object $province = this.getProvince();
        result = result * PRIME + ($province == null ? 43 : $province.hashCode());
        final Object $city = this.getCity();
        result = result * PRIME + ($city == null ? 43 : $city.hashCode());
        final Object $town = this.getTown();
        result = result * PRIME + ($town == null ? 43 : $town.hashCode());
        final Object $street = this.getStreet();
        result = result * PRIME + ($street == null ? 43 : $street.hashCode());
        final Object $createTime = this.getCreateTime();
        result = result * PRIME + ($createTime == null ? 43 : $createTime.hashCode());
        final Object $updateTime = this.getUpdateTime();
        result = result * PRIME + ($updateTime == null ? 43 : $updateTime.hashCode());
        return result;
    }
}
