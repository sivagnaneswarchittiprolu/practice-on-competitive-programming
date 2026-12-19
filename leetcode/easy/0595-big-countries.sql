-- LeetCode 595. Big Countries
-- URL: https://leetcode.com/problems/big-countries/
-- Difficulty: Easy | Language: mysql
-- Runtime: 393 ms | Memory: 0.0B | Submitted: 2026-07-22

# Write your MySQL query statement below
select name,population,area from world
where area >= 3000000 or population >= 25000000
