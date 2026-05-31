SELECT
    COUNT(event_id) AS total_event_count,
    MAX(ticket_price) AS max_ticket_fee,
    MIN(ticket_price) AS min_ticket_fee,
    AVG(ticket_price) AS avg_ticket_fee,
    SUM(ticket_price) AS total_revenue
FROM
    Events
WHERE
    status IN ('Active', 'Completed');
