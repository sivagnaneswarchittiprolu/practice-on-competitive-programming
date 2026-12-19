-- LeetCode 1978. Employees Whose Manager Left the Company
-- URL: https://leetcode.com/problems/employees-whose-manager-left-the-company/
-- Difficulty: Easy | Language: mysql
-- Runtime: 355 ms | Memory: 0.0B | Submitted: 2026-07-22

# Write your MySQL query statement below
select employee_id from employees
where salary<30000  and manager_id not in (
    select employee_id from employees
)
order by employee_id
