package org.example.core.event;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.NoSuchElementException;


@Service
@RequiredArgsConstructor
public class EventService {

    private final EventRepository repository;

    public Page<EventSummary> getAllEvents(Pageable pageable) {
        return repository.findAll(pageable).map(Event::toSummary);
    }

    public EventDetails getEventDetails(String eventId) {
        return repository.findById(eventId)
                .orElseThrow(() -> new NoSuchElementException(String.format("No event with id %s.", eventId)))
                .toDetails();
    }

}
