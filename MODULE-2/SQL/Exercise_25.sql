SELECT
    event_id,
    title,
    event_date,
    ticket_price,
    registration_count,
    RANK() OVER (ORDER BY registration_count DESC) AS popularity_rank
FROM
    (
        SELECT
            e.event_id,
            e.title,
            e.event_date,
            e.ticket_price,
            COUNT(r.registration_id) AS registration_count
        FROM
            Events e
            LEFT JOIN Registrations r ON e.event_id = r.event_id
        GROUP BY
            e.event_id,
            e.title,
            e.event_date,
            e.ticket_price
    ) event_stats
ORDER BY
    popularity_rank;
