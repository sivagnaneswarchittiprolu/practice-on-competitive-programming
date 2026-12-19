-- LeetCode 197. Rising Temperature
-- URL: https://leetcode.com/problems/rising-temperature/
-- Difficulty: Easy | Language: mysql
-- Runtime: 527 ms | Memory: 0.0B | Submitted: 2026-07-22

# Write your MySQL query statement below
select w1.id from weather as w1
join weather as w2 on DATEDIFF(w1.recordDate,w2.recordDate)=1
where w1.temperature >w2.temperature
