SELECT
    event_id,
    title,
    description,
    event_date,
    location,
    status
FROM
    Events
WHERE
    LOWER(title) LIKE '%fest%'
    OR LOWER(title) LIKE '%festival%'
ORDER BY
    event_date;
