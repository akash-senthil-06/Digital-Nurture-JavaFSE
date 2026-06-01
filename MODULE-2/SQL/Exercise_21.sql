SELECT
    event_id,
    UPPER(title) AS title_uppercase,
    LOWER(title) AS title_lowercase,
    CONCAT(location, ', ', city, ', ', country) AS full_address,
    LEN(title) AS title_length
FROM
    Events
ORDER BY
    title;
