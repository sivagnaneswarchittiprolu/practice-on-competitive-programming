-- LeetCode 619. Biggest Single Number
-- URL: https://leetcode.com/problems/biggest-single-number/
-- Difficulty: Easy | Language: mysql
-- Runtime: 490 ms | Memory: 0.0B | Submitted: 2026-07-23

# Write your MySQL query statement below
select MAX(num) as num from MyNumbers
where num in (
    select num from MyNumbers
    group by num
    having count(num)=1
)
