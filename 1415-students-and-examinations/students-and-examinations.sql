# Write your MySQL query statement below
SELECT 
    s.student_id, 
    s.student_name, 
    sub.subject_name, 
    -- COUNT(sub.subject_name) AS attended_exams -- gives wromg answer because it take all as 1 even he not attended exam 
    -- correct one is given below
    COUNT(e.subject_name) AS attended_exams
    
FROM Students s
-- CROSS Join or join 
 CROSS JOIN Subjects sub
LEFT JOIN Examinations e 
    ON s.student_id = e.student_id 
    AND sub.subject_name = e.subject_name
GROUP BY s.student_id,  sub.subject_name
ORDER BY s.student_id, sub.subject_name;
