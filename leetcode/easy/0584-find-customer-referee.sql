-- LeetCode 584. Find Customer Referee
-- URL: https://leetcode.com/problems/find-customer-referee/
-- Difficulty: Easy | Language: mysql
-- Runtime: 594 ms | Memory: 0.0B | Submitted: 2026-07-22

# Write your MySQL query statement below
select name from Customer
where referee_id is null or referee_id != 2
