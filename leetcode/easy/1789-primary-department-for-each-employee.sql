-- LeetCode 1789. Primary Department for Each Employee
-- URL: https://leetcode.com/problems/primary-department-for-each-employee/
-- Difficulty: Easy | Language: mysql
-- Runtime: 603 ms | Memory: 0.0B | Submitted: 2026-07-23

# Write your MySQL query statement below
select employee_id,department_id from employee
where primary_flag = 'Y' OR employee_id in(
    select employee_id from employee
    group by employee_id
    having count(*)=1
)
