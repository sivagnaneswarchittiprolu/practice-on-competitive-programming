-- LeetCode 183. Customers Who Never Order
-- URL: https://leetcode.com/problems/customers-who-never-order/
-- Difficulty: Easy | Language: mysql
-- Runtime: 531 ms | Memory: 0.0B | Submitted: 2026-04-02

# Write your MySQL query statement below
select name as Customers from customers as c
left join orders as o on c.id = o.customerId
where o.customerId is null
