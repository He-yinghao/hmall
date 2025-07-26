package com.hmall.common.domain;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.experimental.Accessors;

import javax.validation.constraints.Min;

@ApiModel(description = "分页查询条件")
@Accessors(chain = true)
public class PageQuery {
    public static final Integer DEFAULT_PAGE_SIZE = 20;
    public static final Integer DEFAULT_PAGE_NUM = 1;
    @ApiModelProperty("页码")
    @Min(value = 1, message = "页码不能小于1")
    private Integer pageNo = DEFAULT_PAGE_NUM;
    @ApiModelProperty("页码")
    @Min(value = 1, message = "每页查询数量不能小于1")
    private Integer pageSize = DEFAULT_PAGE_SIZE;
    @ApiModelProperty("是否升序")
    private Boolean isAsc = true;
    @ApiModelProperty("排序方式")
    private String sortBy;

    public PageQuery() {
    }

    public int from() {
        return (pageNo - 1) * pageSize;
    }

    public <T> Page<T> toMpPage(OrderItem... orderItems) {
        Page<T> page = new Page<>(pageNo, pageSize);
        // 是否手动指定排序方式
        if (orderItems != null && orderItems.length > 0) {
            for (OrderItem orderItem : orderItems) {
                page.addOrder(orderItem);
            }
            return page;
        }
        // 前端是否有排序字段
        if (StrUtil.isNotEmpty(sortBy)) {
            OrderItem orderItem = new OrderItem();
            orderItem.setAsc(isAsc);
            orderItem.setColumn(sortBy);
            page.addOrder(orderItem);
        }
        return page;
    }

    public <T> Page<T> toMpPage(String defaultSortBy, boolean isAsc) {
        if (StringUtils.isBlank(sortBy)) {
            sortBy = defaultSortBy;
            this.isAsc = isAsc;
        }
        Page<T> page = new Page<>(pageNo, pageSize);
        OrderItem orderItem = new OrderItem();
        orderItem.setAsc(this.isAsc);
        orderItem.setColumn(sortBy);
        page.addOrder(orderItem);
        return page;
    }

    public <T> Page<T> toMpPageDefaultSortByCreateTimeDesc() {
        return toMpPage("create_time", false);
    }

    public @Min(value = 1, message = "页码不能小于1") Integer getPageNo() {
        return this.pageNo;
    }

    public @Min(value = 1, message = "每页查询数量不能小于1") Integer getPageSize() {
        return this.pageSize;
    }

    public Boolean getIsAsc() {
        return this.isAsc;
    }

    public String getSortBy() {
        return this.sortBy;
    }

    public PageQuery setPageNo(@Min(value = 1, message = "页码不能小于1") Integer pageNo) {
        this.pageNo = pageNo;
        return this;
    }

    public PageQuery setPageSize(@Min(value = 1, message = "每页查询数量不能小于1") Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }

    public PageQuery setIsAsc(Boolean isAsc) {
        this.isAsc = isAsc;
        return this;
    }

    public PageQuery setSortBy(String sortBy) {
        this.sortBy = sortBy;
        return this;
    }

    public boolean equals(final Object o) {
        if (o == this) return true;
        if (!(o instanceof PageQuery)) return false;
        final PageQuery other = (PageQuery) o;
        if (!other.canEqual((Object) this)) return false;
        final Object this$pageNo = this.getPageNo();
        final Object other$pageNo = other.getPageNo();
        if (this$pageNo == null ? other$pageNo != null : !this$pageNo.equals(other$pageNo)) return false;
        final Object this$pageSize = this.getPageSize();
        final Object other$pageSize = other.getPageSize();
        if (this$pageSize == null ? other$pageSize != null : !this$pageSize.equals(other$pageSize)) return false;
        final Object this$isAsc = this.getIsAsc();
        final Object other$isAsc = other.getIsAsc();
        if (this$isAsc == null ? other$isAsc != null : !this$isAsc.equals(other$isAsc)) return false;
        final Object this$sortBy = this.getSortBy();
        final Object other$sortBy = other.getSortBy();
        if (this$sortBy == null ? other$sortBy != null : !this$sortBy.equals(other$sortBy)) return false;
        return true;
    }

    protected boolean canEqual(final Object other) {
        return other instanceof PageQuery;
    }

    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $pageNo = this.getPageNo();
        result = result * PRIME + ($pageNo == null ? 43 : $pageNo.hashCode());
        final Object $pageSize = this.getPageSize();
        result = result * PRIME + ($pageSize == null ? 43 : $pageSize.hashCode());
        final Object $isAsc = this.getIsAsc();
        result = result * PRIME + ($isAsc == null ? 43 : $isAsc.hashCode());
        final Object $sortBy = this.getSortBy();
        result = result * PRIME + ($sortBy == null ? 43 : $sortBy.hashCode());
        return result;
    }

    public String toString() {
        return "PageQuery(pageNo=" + this.getPageNo() + ", pageSize=" + this.getPageSize() + ", isAsc=" + this.getIsAsc() + ", sortBy=" + this.getSortBy() + ")";
    }
}
