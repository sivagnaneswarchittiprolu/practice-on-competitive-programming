-- LeetCode 1045. Customers Who Bought All Products
-- URL: https://leetcode.com/problems/customers-who-bought-all-products/
-- Difficulty: Medium | Language: mysql
-- Runtime: 855 ms | Memory: 0.0B | Submitted: 2026-07-23

# Write your MySQL query statement below
select c.customer_id from customer as c
join product as p on p.product_key = c.product_key
group by c.customer_id
having count(distinct c.product_key) >= (
    select count(product_key) from product
)
