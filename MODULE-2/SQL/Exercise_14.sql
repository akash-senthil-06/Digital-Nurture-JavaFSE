SELECT
    a.user_id AS user_one_id,
    a.full_name AS user_one_name,
    b.user_id AS user_two_id,
    b.full_name AS user_two_name,
    a.city AS shared_city
FROM
    Users a
    INNER JOIN Users b ON a.city = b.city AND a.user_id < b.user_id
ORDER BY
    a.city,
    a.full_name;
