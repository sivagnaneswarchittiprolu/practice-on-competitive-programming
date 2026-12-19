-- LeetCode 1193. Monthly Transactions I
-- URL: https://leetcode.com/problems/monthly-transactions-i/
-- Difficulty: Medium | Language: mysql
-- Runtime: 693 ms | Memory: 0.0B | Submitted: 2026-07-23

# Write your MySQL query statement below
select date_format(trans_date,'%Y-%m') as month,
country,
count(*) as trans_count,
count(case when state='approved' then 1 end) as approved_count,
sum(amount) as trans_total_amount,
sum(case when state='approved' then amount else 0 end) as approved_total_amount
 from transactions
group by month,country
