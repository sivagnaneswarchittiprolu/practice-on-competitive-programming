-- LeetCode 1907. Count Salary Categories
-- URL: https://leetcode.com/problems/count-salary-categories/
-- Difficulty: Medium | Language: mysql
-- Runtime: 1683 ms | Memory: 0.0B | Submitted: 2026-07-23

# Write your MySQL query statement below
select 'Low Salary' as category, count(
        case 
            when income < 20000 then 1 else null
        end
) as accounts_count
from accounts

UNION ALL
select 'High Salary', count(
        case 
            when income > 50000 then 1 else null
        end
) as accounts_count
from accounts

UNION ALL
select 'Average Salary', count(
        case 
            when income >= 20000 and income<=50000 then 1 else null
        end
) as accounts_count
from accounts
