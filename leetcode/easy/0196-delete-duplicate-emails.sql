-- LeetCode 196. Delete Duplicate Emails
-- URL: https://leetcode.com/problems/delete-duplicate-emails/
-- Difficulty: Easy | Language: mysql
-- Runtime: 1077 ms | Memory: 0.0B | Submitted: 2026-07-23

# Write your MySQL query statement below
delete p1
from person as p1
join person p2
on p1.email=p2.email
where p1.id>p2.id
