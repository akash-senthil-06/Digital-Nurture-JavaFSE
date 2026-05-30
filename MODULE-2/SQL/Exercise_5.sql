SELECT
    event_id,
    title,
    description,
    event_date,
    venue_id,
    status,
    ticket_price
FROM
    Events
WHERE
    event_date BETWEEN '2025-06-01' AND '2025-08-31'
    AND status IN ('Active', 'Upcoming')
    AND ticket_price > 0
ORDER BY
    event_date ASC;
