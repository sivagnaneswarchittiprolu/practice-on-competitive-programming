-- LeetCode 1148. Article Views I
-- URL: https://leetcode.com/problems/article-views-i/
-- Difficulty: Easy | Language: mysql
-- Runtime: 1440 ms | Memory: 0.0B | Submitted: 2026-07-22

# Write your MySQL query statement below
select distinct author_id as id from views
where author_id = viewer_id
order by author_id ASC
