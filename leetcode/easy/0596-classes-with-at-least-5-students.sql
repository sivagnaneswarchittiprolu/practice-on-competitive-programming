-- LeetCode 596. Classes With at Least 5 Students
-- URL: https://leetcode.com/problems/classes-with-at-least-5-students/
-- Difficulty: Easy | Language: mysql
-- Runtime: 327 ms | Memory: 0.0B | Submitted: 2026-04-16

# Write your MySQL query statement below
select class from courses
group by class
having count(*)>=5
