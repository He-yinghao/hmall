package com.hmall.user.domain.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 *
 * </p>
 *
 * @author 虎哥
 * @since 2023-05-05
 */
@Data
@Accessors(chain = true)
@TableName("address")
public class Address implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 省
     */
    private String province;

    /**
     * 市
     */
    private String city;

    /**
     * 县/区
     */
    private String town;

    /**
     * 手机
     */
    private String mobile;

    /**
     * 详细地址
     */
    private String street;

    /**
     * 联系人
     */
    private String contact;

    /**
     * 是否是默认 1默认 0否
     */
    private Integer isDefault;

    /**
     * 备注
     */
    private String notes;

    public Address() {
    }


    public Address setId(Long id) {
        this.id = id;
        return this;
    }

    public Address setUserId(Long userId) {
        this.userId = userId;
        return this;
    }

    public Address setProvince(String province) {
        this.province = province;
        return this;
    }

    public Address setCity(String city) {
        this.city = city;
        return this;
    }

    public Address setTown(String town) {
        this.town = town;
        return this;
    }

    public Address setMobile(String mobile) {
        this.mobile = mobile;
        return this;
    }

    public Address setStreet(String street) {
        this.street = street;
        return this;
    }

    public Address setContact(String contact) {
        this.contact = contact;
        return this;
    }

    public Address setIsDefault(Integer isDefault) {
        this.isDefault = isDefault;
        return this;
    }

    public Address setNotes(String notes) {
        this.notes = notes;
        return this;
    }

    protected boolean canEqual(final Object other) {
        return other instanceof Address;
    }

}
