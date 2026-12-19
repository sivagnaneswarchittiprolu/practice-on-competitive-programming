-- LeetCode 627. Swap Sex of Employees
-- URL: https://leetcode.com/problems/swap-sex-of-employees/
-- Difficulty: Easy | Language: mysql
-- Runtime: 265 ms | Memory: 0.0B | Submitted: 2026-04-03

# Write your MySQL query statement below
update salary
set sex = case sex when 'm' then 'f' else 'm' end
