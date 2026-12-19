-- LeetCode 1084. Sales Analysis III
-- URL: https://leetcode.com/problems/sales-analysis-iii/
-- Difficulty: Easy | Language: mysql
-- Runtime: 1080 ms | Memory: 0.0B | Submitted: 2026-04-03

# Write your MySQL query statement below

SELECT p.product_id ,p.product_name
FROM product p
JOIN sales s
    ON p.product_id=s.product_id
GROUP BY p.product_id,p.product_name
HAVING MIN(s.sale_date)>= '2019-01-01'
    AND MAX(s.sale_date)<= '2019-03-31'
