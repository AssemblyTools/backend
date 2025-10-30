package org.example.core.event;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.example.core.util.PagedResponse;
import org.example.core.util.PaginationUtil;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/v1/events")
@RequiredArgsConstructor
public class EventController {

    private final EventService service;


    @GetMapping
    public ResponseEntity<PagedResponse<EventSummary>> getAllEvents(
            @PageableDefault(page = 0, size = 20) Pageable pageable,
            HttpServletRequest request) {
        Page<EventSummary> page = service.getAllEvents(pageable);

        HttpHeaders headers = PaginationUtil.buildPaginationHeaders(page, request.getRequestURL().toString());
        return ResponseEntity.ok().headers(headers).body(new PagedResponse<>(page));
    }

    @GetMapping("/{event-id}/details")
    public ResponseEntity<EventDetails> getEventDetails(@PathVariable("event-id") String eventId) {
        return ResponseEntity.ok(service.getEventDetails(eventId));
    }

}
