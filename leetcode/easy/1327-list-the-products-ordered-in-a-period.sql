-- LeetCode 1327. List the Products Ordered in a Period
-- URL: https://leetcode.com/problems/list-the-products-ordered-in-a-period/
-- Difficulty: Easy | Language: mysql
-- Runtime: 1092 ms | Memory: 0.0B | Submitted: 2026-07-23

# Write your MySQL query statement below
select p.product_name,
SUM(o.unit) as unit
from products as p
join orders as o on p.product_id = o.product_id
where o.order_date between '2020-02-01 ' and '2020-02-29'
group by product_name
having unit>=100
