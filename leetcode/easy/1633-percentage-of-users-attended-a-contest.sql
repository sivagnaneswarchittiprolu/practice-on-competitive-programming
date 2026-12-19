-- LeetCode 1633. Percentage of Users Attended a Contest
-- URL: https://leetcode.com/problems/percentage-of-users-attended-a-contest/
-- Difficulty: Easy | Language: mysql
-- Runtime: 998 ms | Memory: 0.0B | Submitted: 2026-07-23

# Write your MySQL query statement below
select
contest_id,
ROUND((count(user_id)*100/(select count(user_id) from users)),2) as percentage
from register
group by contest_id
order by percentage desc, contest_id asc
