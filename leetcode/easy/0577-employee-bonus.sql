-- LeetCode 577. Employee Bonus
-- URL: https://leetcode.com/problems/employee-bonus/
-- Difficulty: Easy | Language: mysql
-- Runtime: 1186 ms | Memory: 0.0B | Submitted: 2026-07-22

# Write your MySQL query statement below
select
e.name,
b.bonus
from employee as e
left join bonus as b on e.empId = b.empId
where bonus is null or  bonus < 1000
