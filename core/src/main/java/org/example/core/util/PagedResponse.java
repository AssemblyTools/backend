package org.example.core.util;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.ToString;
import org.springframework.data.domain.Page;

import java.util.List;


@Getter
@ToString
public class PagedResponse<T> {


    @JsonProperty(required = true)
    private final List<T> data;

    @JsonProperty(required = true)
    private final Meta meta;

    public PagedResponse(Page<T> page) {
        this.data = page.getContent();
        this.meta = new Meta(page);
    }


    @Getter
    @ToString
    static class Meta {

        @JsonProperty(required = true)
        private final int page;
        @JsonProperty(required = true)
        private final int size;
        @JsonProperty(required = true)
        private final int totalPages;

        public Meta(Page<?> page) {
            this.page = page.getNumber();
            this.size = page.getSize();
            this.totalPages = page.getTotalPages();
        }
    }

}
