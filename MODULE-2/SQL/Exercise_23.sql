UPDATE e
SET
    e.ticket_price = e.ticket_price * 1.15
FROM
    Events e
    INNER JOIN (
        SELECT
            r.event_id,
            COUNT(r.registration_id) AS reg_count
        FROM
            Registrations r
        GROUP BY
            r.event_id
        HAVING
            COUNT(r.registration_id) >= 50
    ) popular ON e.event_id = popular.event_id
WHERE
    e.status = 'Active';
