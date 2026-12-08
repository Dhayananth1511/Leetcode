-- SELECT 
--     user_id, 
--     name, 
--     mail
-- FROM 
--     Users
-- WHERE 
--     mail REGEXP '^[A-Za-z][A-Za-z0-9_.-]*@leetcode\\.com$'
--     AND mail LIKE BINARY '%@leetcode.com'
-- ORDER BY 
--     user_id ASC;
-- -- 
SELECT 
    user_id, 
    name, 
    mail
FROM 
    Users
WHERE 
    REGEXP_like ( mail ,'^[A-Za-z][A-Za-z0-9_.-]*@leetcode\\.com$','c')
ORDER BY 
    user_id ASC;