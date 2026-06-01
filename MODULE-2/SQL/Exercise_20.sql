SELECT
    event_id,
    title,
    event_date,
    end_date,
    location,
    status
FROM
    Events
WHERE
    MONTH(event_date) = MONTH(CURRENT_DATE)
    AND YEAR(event_date) = YEAR(CURRENT_DATE)
ORDER BY
    event_date;
