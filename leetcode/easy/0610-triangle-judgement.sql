-- LeetCode 610. Triangle Judgement
-- URL: https://leetcode.com/problems/triangle-judgement/
-- Difficulty: Easy | Language: mysql
-- Runtime: 349 ms | Memory: 0.0B | Submitted: 2026-07-23

# Write your MySQL query statement below
select *,case when x+y>z and x+z>y and y+z>x then "Yes" else "No"
end as triangle
from triangle
