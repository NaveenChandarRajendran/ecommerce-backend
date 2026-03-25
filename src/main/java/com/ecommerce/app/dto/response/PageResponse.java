package com.ecommerce.app.dto.response;

import java.util.List;

public class PageResponse<T> {
    private List<T> content;
    private int pageNumber; private int pageSize;
    private long totalElements; private int totalPages;
    private boolean last; private boolean first;

    public PageResponse() {}

    public static <T> Builder<T> builder() { return new Builder<>(); }
    public static class Builder<T> {
        private List<T> content; private int pageNumber; private int pageSize;
        private long totalElements; private int totalPages; private boolean last; private boolean first;

        public Builder<T> content(List<T> v) { this.content = v; return this; }
        public Builder<T> pageNumber(int v) { this.pageNumber = v; return this; }
        public Builder<T> pageSize(int v) { this.pageSize = v; return this; }
        public Builder<T> totalElements(long v) { this.totalElements = v; return this; }
        public Builder<T> totalPages(int v) { this.totalPages = v; return this; }
        public Builder<T> last(boolean v) { this.last = v; return this; }
        public Builder<T> first(boolean v) { this.first = v; return this; }
        public PageResponse<T> build() {
            PageResponse<T> r = new PageResponse<>();
            r.content = content; r.pageNumber = pageNumber; r.pageSize = pageSize;
            r.totalElements = totalElements; r.totalPages = totalPages;
            r.last = last; r.first = first; return r;
        }
    }

    public List<T> getContent() { return content; } public void setContent(List<T> v) { this.content = v; }
    public int getPageNumber() { return pageNumber; } public void setPageNumber(int v) { this.pageNumber = v; }
    public int getPageSize() { return pageSize; } public void setPageSize(int v) { this.pageSize = v; }
    public long getTotalElements() { return totalElements; } public void setTotalElements(long v) { this.totalElements = v; }
    public int getTotalPages() { return totalPages; } public void setTotalPages(int v) { this.totalPages = v; }
    public boolean isLast() { return last; } public void setLast(boolean v) { this.last = v; }
    public boolean isFirst() { return first; } public void setFirst(boolean v) { this.first = v; }
}
