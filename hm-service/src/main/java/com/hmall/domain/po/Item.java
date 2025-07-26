package com.hmall.domain.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 商品表
 * </p>
 *
 * @author 虎哥
 * @since 2023-05-05
 */
@Accessors(chain = true)
@TableName("item")
public class Item implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 商品id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * SKU名称
     */
    private String name;

    /**
     * 价格（分）
     */
    private Integer price;

    /**
     * 库存数量
     */
    private Integer stock;

    /**
     * 商品图片
     */
    private String image;

    /**
     * 类目名称
     */
    private String category;

    /**
     * 品牌名称
     */
    private String brand;

    /**
     * 规格
     */
    private String spec;

    /**
     * 销量
     */
    private Integer sold;

    /**
     * 评论数
     */
    private Integer commentCount;

    /**
     * 是否是推广广告，true/false
     */
    @TableField("isAD")
    private Boolean isAD;

    /**
     * 商品状态 1-正常，2-下架，3-删除
     */
    private Integer status;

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
     * 修改人
     */
    private Long updater;

    public Item() {
    }


    public Long getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public Integer getPrice() {
        return this.price;
    }

    public Integer getStock() {
        return this.stock;
    }

    public String getImage() {
        return this.image;
    }

    public String getCategory() {
        return this.category;
    }

    public String getBrand() {
        return this.brand;
    }

    public String getSpec() {
        return this.spec;
    }

    public Integer getSold() {
        return this.sold;
    }

    public Integer getCommentCount() {
        return this.commentCount;
    }

    public Boolean getIsAD() {
        return this.isAD;
    }

    public Integer getStatus() {
        return this.status;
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

    public Item setId(Long id) {
        this.id = id;
        return this;
    }

    public Item setName(String name) {
        this.name = name;
        return this;
    }

    public Item setPrice(Integer price) {
        this.price = price;
        return this;
    }

    public Item setStock(Integer stock) {
        this.stock = stock;
        return this;
    }

    public Item setImage(String image) {
        this.image = image;
        return this;
    }

    public Item setCategory(String category) {
        this.category = category;
        return this;
    }

    public Item setBrand(String brand) {
        this.brand = brand;
        return this;
    }

    public Item setSpec(String spec) {
        this.spec = spec;
        return this;
    }

    public Item setSold(Integer sold) {
        this.sold = sold;
        return this;
    }

    public Item setCommentCount(Integer commentCount) {
        this.commentCount = commentCount;
        return this;
    }

    public Item setIsAD(Boolean isAD) {
        this.isAD = isAD;
        return this;
    }

    public Item setStatus(Integer status) {
        this.status = status;
        return this;
    }

    public Item setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
        return this;
    }

    public Item setUpdateTime(LocalDateTime updateTime) {
        this.updateTime = updateTime;
        return this;
    }

    public Item setCreater(Long creater) {
        this.creater = creater;
        return this;
    }

    public Item setUpdater(Long updater) {
        this.updater = updater;
        return this;
    }

    public String toString() {
        return "Item(id=" + this.getId() + ", name=" + this.getName() + ", price=" + this.getPrice() + ", stock=" + this.getStock() + ", image=" + this.getImage() + ", category=" + this.getCategory() + ", brand=" + this.getBrand() + ", spec=" + this.getSpec() + ", sold=" + this.getSold() + ", commentCount=" + this.getCommentCount() + ", isAD=" + this.getIsAD() + ", status=" + this.getStatus() + ", createTime=" + this.getCreateTime() + ", updateTime=" + this.getUpdateTime() + ", creater=" + this.getCreater() + ", updater=" + this.getUpdater() + ")";
    }

    public boolean equals(final Object o) {
        if (o == this) return true;
        if (!(o instanceof Item)) return false;
        final Item other = (Item) o;
        if (!other.canEqual((Object) this)) return false;
        final Object this$id = this.getId();
        final Object other$id = other.getId();
        if (this$id == null ? other$id != null : !this$id.equals(other$id)) return false;
        final Object this$name = this.getName();
        final Object other$name = other.getName();
        if (this$name == null ? other$name != null : !this$name.equals(other$name)) return false;
        final Object this$price = this.getPrice();
        final Object other$price = other.getPrice();
        if (this$price == null ? other$price != null : !this$price.equals(other$price)) return false;
        final Object this$stock = this.getStock();
        final Object other$stock = other.getStock();
        if (this$stock == null ? other$stock != null : !this$stock.equals(other$stock)) return false;
        final Object this$image = this.getImage();
        final Object other$image = other.getImage();
        if (this$image == null ? other$image != null : !this$image.equals(other$image)) return false;
        final Object this$category = this.getCategory();
        final Object other$category = other.getCategory();
        if (this$category == null ? other$category != null : !this$category.equals(other$category)) return false;
        final Object this$brand = this.getBrand();
        final Object other$brand = other.getBrand();
        if (this$brand == null ? other$brand != null : !this$brand.equals(other$brand)) return false;
        final Object this$spec = this.getSpec();
        final Object other$spec = other.getSpec();
        if (this$spec == null ? other$spec != null : !this$spec.equals(other$spec)) return false;
        final Object this$sold = this.getSold();
        final Object other$sold = other.getSold();
        if (this$sold == null ? other$sold != null : !this$sold.equals(other$sold)) return false;
        final Object this$commentCount = this.getCommentCount();
        final Object other$commentCount = other.getCommentCount();
        if (this$commentCount == null ? other$commentCount != null : !this$commentCount.equals(other$commentCount))
            return false;
        final Object this$isAD = this.getIsAD();
        final Object other$isAD = other.getIsAD();
        if (this$isAD == null ? other$isAD != null : !this$isAD.equals(other$isAD)) return false;
        final Object this$status = this.getStatus();
        final Object other$status = other.getStatus();
        if (this$status == null ? other$status != null : !this$status.equals(other$status)) return false;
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
        return true;
    }

    protected boolean canEqual(final Object other) {
        return other instanceof Item;
    }

    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $id = this.getId();
        result = result * PRIME + ($id == null ? 43 : $id.hashCode());
        final Object $name = this.getName();
        result = result * PRIME + ($name == null ? 43 : $name.hashCode());
        final Object $price = this.getPrice();
        result = result * PRIME + ($price == null ? 43 : $price.hashCode());
        final Object $stock = this.getStock();
        result = result * PRIME + ($stock == null ? 43 : $stock.hashCode());
        final Object $image = this.getImage();
        result = result * PRIME + ($image == null ? 43 : $image.hashCode());
        final Object $category = this.getCategory();
        result = result * PRIME + ($category == null ? 43 : $category.hashCode());
        final Object $brand = this.getBrand();
        result = result * PRIME + ($brand == null ? 43 : $brand.hashCode());
        final Object $spec = this.getSpec();
        result = result * PRIME + ($spec == null ? 43 : $spec.hashCode());
        final Object $sold = this.getSold();
        result = result * PRIME + ($sold == null ? 43 : $sold.hashCode());
        final Object $commentCount = this.getCommentCount();
        result = result * PRIME + ($commentCount == null ? 43 : $commentCount.hashCode());
        final Object $isAD = this.getIsAD();
        result = result * PRIME + ($isAD == null ? 43 : $isAD.hashCode());
        final Object $status = this.getStatus();
        result = result * PRIME + ($status == null ? 43 : $status.hashCode());
        final Object $createTime = this.getCreateTime();
        result = result * PRIME + ($createTime == null ? 43 : $createTime.hashCode());
        final Object $updateTime = this.getUpdateTime();
        result = result * PRIME + ($updateTime == null ? 43 : $updateTime.hashCode());
        final Object $creater = this.getCreater();
        result = result * PRIME + ($creater == null ? 43 : $creater.hashCode());
        final Object $updater = this.getUpdater();
        result = result * PRIME + ($updater == null ? 43 : $updater.hashCode());
        return result;
    }
}
