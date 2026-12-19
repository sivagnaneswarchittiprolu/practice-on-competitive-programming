-- LeetCode 1667. Fix Names in a Table
-- URL: https://leetcode.com/problems/fix-names-in-a-table/
-- Difficulty: Easy | Language: mysql
-- Runtime: 665 ms | Memory: 0.0B | Submitted: 2026-07-22

# Write your MySQL query statement below
select user_id,
concat(upper(substr(name,1,1)),lower(substr(name,2,length(name)))) as name from users
order by user_id
