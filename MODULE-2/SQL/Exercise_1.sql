SELECT
    u.full_name,
    u.email,
    u.city,
    e.title AS event_title,
    e.event_date,
    e.location
FROM
    Users u
    INNER JOIN Registrations r ON u.user_id = r.user_id
    INNER JOIN Events e ON r.event_id = e.event_id
WHERE
    e.event_date >= CURRENT_DATE
    AND LOWER(u.city) = LOWER(e.location);
