-- LeetCode 175. Combine Two Tables
-- URL: https://leetcode.com/problems/combine-two-tables/
-- Difficulty: Easy | Language: mysql
-- Runtime: 489 ms | Memory: 0.0B | Submitted: 2026-07-22

# Write your MySQL query statement below
SELECT FirstName, LastName, City, State
from Person left join Address
on Person.PersonId = Address.PersonId;
