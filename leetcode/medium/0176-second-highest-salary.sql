-- LeetCode 176. Second Highest Salary
-- URL: https://leetcode.com/problems/second-highest-salary/
-- Difficulty: Medium | Language: mysql
-- Runtime: 328 ms | Memory: 0.0B | Submitted: 2026-07-22


    select 
    case 
        when count(distinct salary)>1 then (select distinct salary  from employee order by salary desc limit 1 offset 1)
        else null
    end as SecondHighestSalary
    from employee
