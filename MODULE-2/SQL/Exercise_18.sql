SELECT
    c.category_id,
    c.category_name,
    COUNT(DISTINCT e.event_id) AS events_in_category,
    COUNT(r.registration_id) AS total_registrations,
    ROUND(COALESCE(AVG(e.ticket_price), 0), 2) AS avg_ticket_price
FROM
    Categories c
    LEFT JOIN Events e ON c.category_id = e.category_id
    LEFT JOIN Registrations r ON e.event_id = r.event_id
GROUP BY
    c.category_id,
    c.category_name
ORDER BY
    total_registrations DESC;
