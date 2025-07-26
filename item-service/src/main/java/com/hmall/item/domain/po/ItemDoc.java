package com.hmall.item.domain.po;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * <p>
 * 商品表
 * </p>
 *
 * @author 虎哥
 * @since 2023-05-05
 */
@Data
@TableName("item")
@ApiModel("索引库实体")
public class ItemDoc {

    private static final long serialVersionUID = 1L;

    /**
     * 商品id
     */
    @ApiModelProperty("商品id")
    private String id;

    /**
     * SKU名称
     */
    @ApiModelProperty("商品名称")
    private String name;

    /**
     * 价格（分）
     */
    @ApiModelProperty("价格（分）")
    private Integer price;

    /**
     * 商品图片
     */
    @ApiModelProperty("商品图片")
    private String image;

    /**
     * 类目名称
     */
    @ApiModelProperty("商品类目")
    private String category;

    /**
     * 品牌名称
     */
    @ApiModelProperty("商品品牌")
    private String brand;


    /**
     * 销量
     */
    @ApiModelProperty("销量")
    private Integer sold;

    /**
     * 评论数
     */
    @ApiModelProperty("评论数")
    private Integer commentCount;

    /**
     * 是否是推广广告，true/false
     */
    @ApiModelProperty("是否是推广广告，true/false")
    @TableField("isAD")
    private Boolean isAD;

    /**
     * 更新时间
     */
    @ApiModelProperty("更新时间")
    private LocalDateTime updateTime;
}
