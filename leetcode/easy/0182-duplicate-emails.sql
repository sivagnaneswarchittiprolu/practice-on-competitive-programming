-- LeetCode 182. Duplicate Emails
-- URL: https://leetcode.com/problems/duplicate-emails/
-- Difficulty: Easy | Language: mysql
-- Runtime: 353 ms | Memory: 0.0B | Submitted: 2026-03-17

# Write your MySQL query statement below
SELECT email FROM PERSON
GROUP BY email
HAVING COUNT(email)>1;
