-- LeetCode 1251. Average Selling Price
-- URL: https://leetcode.com/problems/average-selling-price/
-- Difficulty: Easy | Language: mysql
-- Runtime: 1019 ms | Memory: 0.0B | Submitted: 2026-07-22

# Write your MySQL query statement below
select p.product_id,
IFNULL(ROUND(SUM(p.price*u.units)/SUM(u.units),2),0) as average_price
from prices as p
left join unitssold as u on p.product_id = u.product_id and u.purchase_date between p.start_date and p.end_date
group by product_id
