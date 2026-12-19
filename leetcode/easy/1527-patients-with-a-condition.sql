-- LeetCode 1527. Patients With a Condition
-- URL: https://leetcode.com/problems/patients-with-a-condition/
-- Difficulty: Easy | Language: mysql
-- Runtime: 453 ms | Memory: 0.0B | Submitted: 2026-07-22

# Write your MySQL query statement below
select * from patients
where conditions like "% DIAB1%" or conditions like "DIAB1%"
