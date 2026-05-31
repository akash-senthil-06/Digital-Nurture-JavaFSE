SELECT
    event_id,
    title,
    event_date,
    ticket_price,
    avg_rating
FROM
    (
        SELECT
            e.event_id,
            e.title,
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
    ) event_with_ratings
WHERE
    avg_rating > (
        SELECT
            COALESCE(AVG(f2.rating), 0)
        FROM
            Feedback f2
    )
ORDER BY
    avg_rating DESC;
