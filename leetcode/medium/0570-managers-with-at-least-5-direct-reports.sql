-- LeetCode 570. Managers with at Least 5 Direct Reports
-- URL: https://leetcode.com/problems/managers-with-at-least-5-direct-reports/
-- Difficulty: Medium | Language: mysql
-- Runtime: 378 ms | Memory: 0.0B | Submitted: 2026-07-22

# Write your MySQL query statement below
select name from employee
where id in (
    select managerId from employee
    group by managerId
    having count(*)>=5
)
