SELECT
    c.category_id,
    c.category_name,
    COUNT(e.event_id) AS number_of_events
FROM
    Categories c
    INNER JOIN Events e ON c.category_id = e.category_id
GROUP BY
    c.category_id,
    c.category_name
HAVING
    COUNT(e.event_id) > 5
ORDER BY
    number_of_events DESC;
