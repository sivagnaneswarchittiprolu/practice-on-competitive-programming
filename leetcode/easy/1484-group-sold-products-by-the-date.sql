-- LeetCode 1484. Group Sold Products By The Date
-- URL: https://leetcode.com/problems/group-sold-products-by-the-date/
-- Difficulty: Easy | Language: mysql
-- Runtime: 1464 ms | Memory: 0.0B | Submitted: 2026-07-23

# Write your MySQL query statement below
select sell_date,count(distinct product) as num_sold, GROUP_CONCAT( distinct product order by product separator ',') as products
from activities
group by sell_date
