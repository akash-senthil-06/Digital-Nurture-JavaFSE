SELECT
    u.user_id,
    u.full_name,
    u.email,
    u.phone
FROM
    Users u
WHERE
    EXISTS (
        SELECT
            1
        FROM
            Feedback f
        WHERE
            f.user_id = u.user_id
    )
ORDER BY
    u.full_name;
