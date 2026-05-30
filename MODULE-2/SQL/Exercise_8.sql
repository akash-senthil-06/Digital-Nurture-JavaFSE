SELECT DISTINCT
    c.category_id,
    c.category_name,
    c.description
FROM
    Categories c
    INNER JOIN Events e ON c.category_id = e.category_id
WHERE
    e.status = 'Active'
ORDER BY
    c.category_name;
