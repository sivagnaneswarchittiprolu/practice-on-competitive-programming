-- LeetCode 1517. Find Users With Valid E-Mails
-- URL: https://leetcode.com/problems/find-users-with-valid-e-mails/
-- Difficulty: Easy | Language: mysql
-- Runtime: 1009 ms | Memory: 0.0B | Submitted: 2026-07-22

# Write your MySQL query statement below
select * from users
where mail REGEXP '^[A-Za-z][A-Za-z0-9_.-]*@leetcode\\.com$' and mail like binary '%@leetcode.com'
