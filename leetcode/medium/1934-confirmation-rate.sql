-- LeetCode 1934. Confirmation Rate
-- URL: https://leetcode.com/problems/confirmation-rate/
-- Difficulty: Medium | Language: mysql
-- Runtime: 712 ms | Memory: 0.0B | Submitted: 2026-07-23

# Write your MySQL query statement below
select
s.user_id,
ROUND(AVG(if(c.action="confirmed",1,0)),2) as confirmation_rate from signups as s
left join confirmations as c on s.user_id = c.user_id
group by s.user_id
