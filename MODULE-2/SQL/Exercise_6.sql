SELECT
    TOP 5
    e.event_id,
    e.title AS event_name,
    e.event_date,
    e.ticket_price,
    COALESCE(AVG(f.rating), 0) AS avg_rating
FROM
    Events e
    LEFT JOIN Feedback f ON e.event_id = f.event_id
GROUP BY
    e.event_id,
    e.title,
    e.event_date,
    e.ticket_price
ORDER BY
    avg_rating DESC;
