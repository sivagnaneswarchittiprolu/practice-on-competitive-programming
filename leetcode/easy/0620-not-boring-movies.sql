-- LeetCode 620. Not Boring Movies
-- URL: https://leetcode.com/problems/not-boring-movies/
-- Difficulty: Easy | Language: mysql
-- Runtime: 284 ms | Memory: 0.0B | Submitted: 2026-07-22

# Write your MySQL query statement below
select * from cinema
where id%2!=0 and description != "boring"
order by rating desc
