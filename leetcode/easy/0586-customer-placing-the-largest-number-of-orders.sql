-- LeetCode 586. Customer Placing the Largest Number of Orders
-- URL: https://leetcode.com/problems/customer-placing-the-largest-number-of-orders/
-- Difficulty: Easy | Language: mysql
-- Runtime: 573 ms | Memory: 0.0B | Submitted: 2026-07-22

select customer_number from orders
group by customer_number
order by count(*) desc limit 1
