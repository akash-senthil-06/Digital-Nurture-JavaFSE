SELECT
    event_id,
    title,
    event_date,
    ticket_price,
    CASE
        WHEN ticket_price = 0 THEN 'Free'
        WHEN ticket_price BETWEEN 0.01 AND 500.00 THEN 'Low'
        ELSE 'Premium'
    END AS price_category
FROM
    Events
ORDER BY
    ticket_price ASC;
