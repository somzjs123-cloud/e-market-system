package com.emarket.common;

/**
 * 分页信息封装类 —— 返回给前端的分页元数据
 *
 * 包含总记录数、当前页码、每页大小、总页数四个字段
 */
public class PageInfo {
    /** 总记录数 */
    private Long total;
    /** 当前页码 (从1开始) */
    private Integer page;
    /** 每页显示数量 */
    private Integer pageSize;
    /** 总页数 = ceil(total / pageSize) */
    private Integer totalPages;

    public PageInfo() {}

    /**
     * 全参构造器
     * @param total      总记录数
     * @param page       当前页码
     * @param pageSize   每页大小
     * @param totalPages 总页数
     */
    public PageInfo(Long total, Integer page, Integer pageSize, Integer totalPages) {
        this.total = total;
        this.page = page;
        this.pageSize = pageSize;
        this.totalPages = totalPages;
    }

    /**
     * 静态工厂方法 —— 根据总记录数和分页参数计算总页数并创建 PageInfo
     * @param total    总记录数
     * @param page     当前页码
     * @param pageSize 每页大小
     * @return PageInfo 实例
     */
    public static PageInfo of(Long total, Integer page, Integer pageSize) {
        int totalPages = (int) Math.ceil((double) total / pageSize);
        return new PageInfo(total, page, pageSize, totalPages);
    }

    // ====== Getter / Setter ======
    public Long getTotal() { return total; }
    public void setTotal(Long total) { this.total = total; }
    public Integer getPage() { return page; }
    public void setPage(Integer page) { this.page = page; }
    public Integer getPageSize() { return pageSize; }
    public void setPageSize(Integer pageSize) { this.pageSize = pageSize; }
    public Integer getTotalPages() { return totalPages; }
    public void setTotalPages(Integer totalPages) { this.totalPages = totalPages; }
}
