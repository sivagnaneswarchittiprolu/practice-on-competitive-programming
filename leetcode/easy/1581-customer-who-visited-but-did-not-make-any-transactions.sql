-- LeetCode 1581. Customer Who Visited but Did Not Make Any Transactions
-- URL: https://leetcode.com/problems/customer-who-visited-but-did-not-make-any-transactions/
-- Difficulty: Easy | Language: mysql
-- Runtime: 1560 ms | Memory: 0.0B | Submitted: 2026-07-22

# Write your MySQL query statement below
select distinct customer_id,count(*) as count_no_trans
from visits v
where v.visit_id not in(
    select visit_id from transactions
)
group by customer_id
