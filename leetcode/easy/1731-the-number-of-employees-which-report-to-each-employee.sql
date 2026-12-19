-- LeetCode 1731. The Number of Employees Which Report to Each Employee
-- URL: https://leetcode.com/problems/the-number-of-employees-which-report-to-each-employee/
-- Difficulty: Easy | Language: mysql
-- Runtime: 730 ms | Memory: 0.0B | Submitted: 2026-07-23

# Write your MySQL query statement below
select e1.employee_id,
e1.name,
count(e2.reports_to) as reports_count,
ROUND(avg(e2.age)) as average_age
from employees e1
join employees e2 on e1.employee_id = e2.reports_to
group by e1.employee_id
order by e1.employee_id
