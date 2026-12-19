-- LeetCode 1050. Actors and Directors Who Cooperated At Least Three Times
-- URL: https://leetcode.com/problems/actors-and-directors-who-cooperated-at-least-three-times/
-- Difficulty: Easy | Language: mysql
-- Runtime: 367 ms | Memory: 0.0B | Submitted: 2026-04-03

# Write your MySQL query statement below
select actor_id,director_id from ActorDirector
group by actor_id,director_id
having count(*)>=3
