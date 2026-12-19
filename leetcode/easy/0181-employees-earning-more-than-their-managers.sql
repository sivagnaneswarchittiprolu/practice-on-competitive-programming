-- LeetCode 181. Employees Earning More Than Their Managers
-- URL: https://leetcode.com/problems/employees-earning-more-than-their-managers/
-- Difficulty: Easy | Language: mysql
-- Runtime: 379 ms | Memory: 0.0B | Submitted: 2026-03-17

# Write your MySQL query statement below
SELECT e2.name as Employee
from employee e1
INNER JOIN employee e2 on e1.id = e2.managerID
where e1.salary < e2.salary
