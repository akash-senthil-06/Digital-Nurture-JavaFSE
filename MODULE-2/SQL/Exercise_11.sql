SELECT
    event_id,
    title,
    description,
    event_date,
    end_date,
    location,
    status
FROM
    Events
WHERE
    event_date BETWEEN '2025-07-01' AND '2025-09-30'
    AND status IN ('Upcoming', 'Active')
ORDER BY
    event_date ASC;
