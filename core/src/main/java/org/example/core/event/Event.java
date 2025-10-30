package org.example.core.event;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.ToString;
import org.hibernate.annotations.UuidGenerator;


@Getter
@ToString
@Entity
@Table(name = "events")
public class Event {

    @Id
    @UuidGenerator
    @Column(name = "id", nullable = false, updatable = false, columnDefinition = "CHAR(36)")
    private String id;

    @Column(name = "title", nullable = false, unique = true)
    private String title;

    @Column(name = "description")
    private String description;


    public EventSummary toSummary() {
        return new EventSummary(getId(), getTitle());
    }

    public EventDetails toDetails() {
        return new EventDetails(toSummary(), getDescription());
    }

}
