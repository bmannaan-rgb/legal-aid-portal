package com.legalaid.dto;

import java.util.List;

/**
 * Response wrapper returned by GET /api/search?q=...
 */
public class SearchResponse {

    private String query;
    private int totalResults;
    private List<SearchResultItem> results;

    public SearchResponse() {
    }

    public SearchResponse(String query, List<SearchResultItem> results) {
        this.query = query;
        this.results = results;
        this.totalResults = results != null ? results.size() : 0;
    }

    public String getQuery() {
        return query;
    }

    public void setQuery(String query) {
        this.query = query;
    }

    public int getTotalResults() {
        return totalResults;
    }

    public void setTotalResults(int totalResults) {
        this.totalResults = totalResults;
    }

    public List<SearchResultItem> getResults() {
        return results;
    }

    public void setResults(List<SearchResultItem> results) {
        this.results = results;
        this.totalResults = results != null ? results.size() : 0;
    }

    /**
     * Individual matching item across rights, legal aid, resources, or FAQs.
     */
    public static class SearchResultItem {

        private Long id;
        private String title;
        private String description;
        private String category;
        private String contentType;
        private String pageIdentifier;
        private String resourceEndpoint;

        public SearchResultItem() {
        }

        public SearchResultItem(
                Long id,
                String title,
                String description,
                String category,
                String contentType,
                String pageIdentifier,
                String resourceEndpoint) {
            this.id = id;
            this.title = title;
            this.description = description;
            this.category = category;
            this.contentType = contentType;
            this.pageIdentifier = pageIdentifier;
            this.resourceEndpoint = resourceEndpoint;
        }

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public String getCategory() {
            return category;
        }

        public void setCategory(String category) {
            this.category = category;
        }

        public String getContentType() {
            return contentType;
        }

        public void setContentType(String contentType) {
            this.contentType = contentType;
        }

        public String getPageIdentifier() {
            return pageIdentifier;
        }

        public void setPageIdentifier(String pageIdentifier) {
            this.pageIdentifier = pageIdentifier;
        }

        public String getResourceEndpoint() {
            return resourceEndpoint;
        }

        public void setResourceEndpoint(String resourceEndpoint) {
            this.resourceEndpoint = resourceEndpoint;
        }
    }
}
