DELETE FROM Registrations
WHERE
    event_id IN (
        SELECT
            event_id
        FROM
            Events
        WHERE
            event_date < DATEADD(YEAR, -1, CURRENT_DATE)
    );
