-- LeetCode 1378. Replace Employee ID With The Unique Identifier
-- URL: https://leetcode.com/problems/replace-employee-id-with-the-unique-identifier/
-- Difficulty: Easy | Language: mysql
-- Runtime: 1239 ms | Memory: 0.0B | Submitted: 2026-07-23

# Write your MySQL query statement below
select
eu.unique_id,
e.name
from employees as e
left join EmployeeUNI as eu on e.id = eu.id
