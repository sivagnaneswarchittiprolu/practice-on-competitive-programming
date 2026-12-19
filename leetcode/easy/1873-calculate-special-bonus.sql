-- LeetCode 1873. Calculate Special Bonus
-- URL: https://leetcode.com/problems/calculate-special-bonus/
-- Difficulty: Easy | Language: mysql
-- Runtime: 709 ms | Memory: 0.0B | Submitted: 2026-07-22

# Write your MySQL query statement below
select employee_id,
case 
    when employee_id%2!=0 && name not like 'M%' then salary
    else 0
end as bonus
from employees
order by employee_id
