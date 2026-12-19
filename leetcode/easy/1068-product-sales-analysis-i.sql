-- LeetCode 1068. Product Sales Analysis I
-- URL: https://leetcode.com/problems/product-sales-analysis-i/
-- Difficulty: Easy | Language: mysql
-- Runtime: 1373 ms | Memory: 0.0B | Submitted: 2026-07-22

# Write your MySQL query statement below
select
p.product_name,
s.year,
s.price
from sales as s
left join product as p on p.product_id = s.product_id
