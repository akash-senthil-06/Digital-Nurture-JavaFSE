SELECT
    ev.event_id,
    ev.title AS event_title,
    ev.event_date,
    ev.status,
    COUNT(r.registration_id) AS total_registrations
FROM
    Events ev
    LEFT JOIN Registrations r ON ev.event_id = r.event_id
GROUP BY
    ev.event_id,
    ev.title,
    ev.event_date,
    ev.status
ORDER BY
    total_registrations DESC;
