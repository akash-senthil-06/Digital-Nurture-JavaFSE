SELECT
    u.user_id,
    u.full_name AS participant_name,
    u.email,
    r.registration_date,
    e.title AS event_title,
    e.event_date,
    e.location,
    c.category_name
FROM
    Users u
    INNER JOIN Registrations r ON u.user_id = r.user_id
    INNER JOIN Events e ON r.event_id = e.event_id
    INNER JOIN Categories c ON e.category_id = c.category_id
ORDER BY
    r.registration_date DESC;
