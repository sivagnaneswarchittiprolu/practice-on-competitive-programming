-- LeetCode 1757. Recyclable and Low Fat Products
-- URL: https://leetcode.com/problems/recyclable-and-low-fat-products/
-- Difficulty: Easy | Language: mysql
-- Runtime: 560 ms | Memory: 0.0B | Submitted: 2026-07-22

# Write your MySQL query statement below
select product_id from products
where low_fats='Y' and recyclable='Y'
