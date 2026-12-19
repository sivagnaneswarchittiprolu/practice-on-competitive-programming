-- LeetCode 1280. Students and Examinations
-- URL: https://leetcode.com/problems/students-and-examinations/
-- Difficulty: Easy | Language: mysql
-- Runtime: 1148 ms | Memory: 0.0B | Submitted: 2026-04-16

# Write your MySQL query statement below
select
s.student_id,
s.student_name,
su.subject_name,
count(e.student_id) as attended_exams
from students as s
cross join subjects as su
left join examinations as e on s.student_id = e.student_id and su.subject_name = e.subject_name
group by s.student_id,s.student_name,su.subject_name
order by s.student_id,s.student_name,su.subject_name
