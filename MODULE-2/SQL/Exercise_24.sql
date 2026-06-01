CREATE VIEW UpcomingEventDetails AS
SELECT
    e.event_id,
    e.title,
    e.description,
    e.event_date,
    e.location,
    e.ticket_price,
    c.category_name,
    v.venue_name,
    v.capacity,
    COUNT(r.registration_id) AS registered_attendees
FROM
    Events e
    INNER JOIN Categories c ON e.category_id = c.category_id
    INNER JOIN Venues v ON e.venue_id = v.venue_id
    LEFT JOIN Registrations r ON e.event_id = r.event_id
WHERE
    e.event_date >= CURRENT_DATE
    AND e.status = 'Upcoming'
GROUP BY
    e.event_id,
    e.title,
    e.description,
    e.event_date,
    e.location,
    e.ticket_price,
    c.category_name,
    v.venue_name,
    v.capacity;
