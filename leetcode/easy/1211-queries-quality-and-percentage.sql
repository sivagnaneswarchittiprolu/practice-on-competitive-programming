-- LeetCode 1211. Queries Quality and Percentage
-- URL: https://leetcode.com/problems/queries-quality-and-percentage/
-- Difficulty: Easy | Language: mysql
-- Runtime: 372 ms | Memory: 0.0B | Submitted: 2026-07-23

# Write your MySQL query statement below
select query_name,ROUND(avg(rating/position),2) as quality,ROUND(sum(case when rating < 3 then 1 else 0 end)*100/count(*),2) as poor_query_percentage
from queries
group by query_name
