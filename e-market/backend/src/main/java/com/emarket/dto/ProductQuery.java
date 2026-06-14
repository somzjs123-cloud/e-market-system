package com.emarket.dto;

/**
 * 商品查询请求 DTO —— 接收前端的查询参数
 *
 * 支持分页查询(默认第1页, 每页10条)、关键词模糊搜索、按分类筛选
 */
public class ProductQuery {
    /** 当前页码, 默认第1页 */
    private Integer page = 1;
    /** 每页显示数量, 默认10条 */
    private Integer pageSize = 10;
    /** 搜索关键词 (对商品名称做 LIKE 模糊匹配) */
    private String keyword;
    /** 商品分类 (精确匹配) */
    private String category;

    public Integer getPage() { return page; }
    public void setPage(Integer page) { this.page = page; }
    public Integer getPageSize() { return pageSize; }
    public void setPageSize(Integer pageSize) { this.pageSize = pageSize; }
    public String getKeyword() { return keyword; }
    public void setKeyword(String keyword) { this.keyword = keyword; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
}
