-- LeetCode 1661. Average Time of Process per Machine
-- URL: https://leetcode.com/problems/average-time-of-process-per-machine/
-- Difficulty: Easy | Language: mysql
-- Runtime: 274 ms | Memory: 0.0B | Submitted: 2026-07-22

select a1.machine_id,ROUND(avg(a2.timestamp-a1.timestamp),3) as processing_time
from activity as a1
join activity as a2 on
a1.machine_id = a2.machine_id and a1.process_id = a2.process_id and a1.activity_type="start" and a2.activity_type = "end"
group by a1.machine_id
