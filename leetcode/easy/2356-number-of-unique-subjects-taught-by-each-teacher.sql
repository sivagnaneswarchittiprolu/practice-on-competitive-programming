-- LeetCode 2356. Number of Unique Subjects Taught by Each Teacher
-- URL: https://leetcode.com/problems/number-of-unique-subjects-taught-by-each-teacher/
-- Difficulty: Easy | Language: mysql
-- Runtime: 595 ms | Memory: 0.0B | Submitted: 2026-07-23

# Write your MySQL query statement below
select teacher_id,count(distinct subject_id) as cnt from teacher
group by teacher_id
