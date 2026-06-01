SELECT
    f.feedback_id,
    f.event_id,
    f.user_id,
    f.rating,
    COALESCE(f.comments, 'No feedback provided') AS feedback_comment,
    f.created_at
FROM
    Feedback f
ORDER BY
    f.created_at DESC;
