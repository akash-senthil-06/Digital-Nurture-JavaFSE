SELECT
    e.event_id,
    e.title,
    e.event_date,
    ROUND(AVG(f.rating), 2) AS average_rating,
    COUNT(f.feedback_id) AS feedback_count
FROM
    Events e
    INNER JOIN Feedback f ON e.event_id = f.event_id
GROUP BY
    e.event_id,
    e.title,
    e.event_date
HAVING
    COUNT(f.feedback_id) >= 10
    AND AVG(f.rating) >= 4.0;
