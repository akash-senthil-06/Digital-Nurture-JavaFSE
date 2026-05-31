SELECT
    event_id,
    title AS event_name,
    'Upcoming' AS period
FROM
    Events
WHERE
    event_date >= CURRENT_DATE
UNION
SELECT
    event_id,
    title AS event_name,
    'Past' AS period
FROM
    Events
WHERE
    event_date < CURRENT_DATE
ORDER BY
    event_name;
