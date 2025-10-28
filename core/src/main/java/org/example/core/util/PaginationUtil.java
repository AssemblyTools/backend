package org.example.core.util;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpHeaders;

public final class PaginationUtil {
    private PaginationUtil() {}

    public static HttpHeaders buildPaginationHeaders(Page<?> page, String baseUrl) {
        HttpHeaders headers = new HttpHeaders();
        headers.add("X-Total-Count", String.valueOf(page.getTotalElements()));

        // <url?page=...&size=...>; rel="next",...
        StringBuilder link = new StringBuilder();
        if (page.hasNext()) {
            int next = page.getNumber() + 1;
            link.append(buildLink(baseUrl, next, page.getSize(), "next")).append(", ");
        }
        if (page.hasPrevious()) {
            int prev = page.getNumber() - 1;
            link.append(buildLink(baseUrl, prev, page.getSize(), "prev")).append(", ");
        }

        link.append(buildLink(baseUrl, 0, page.getSize(), "first")).append(", ");
        int last = page.getTotalPages() == 0 ? 0 : page.getTotalPages() - 1;
        link.append(buildLink(baseUrl, last, page.getSize(), "last"));

        headers.add(HttpHeaders.LINK, link.toString());
        return headers;
    }

    private static String buildLink(String baseUrl, int page, int size, String rel) {
        return "<" + baseUrl + "?page=" + page + "&size=" + size + ">; rel=\"" + rel + "\"";
    }
}
