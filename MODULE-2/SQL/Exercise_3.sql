SELECT
    user_id,
    full_name,
    email,
    city
FROM
    Users
WHERE
    user_id IN (
        SELECT
            r.user_id
        FROM
            Registrations r
        GROUP BY
            r.user_id
        HAVING
            COUNT(r.event_id) > 3
    );
