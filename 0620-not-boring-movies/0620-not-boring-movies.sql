# Write your MySQL query statement below
select * from Cinema where id%2=1 and id not in(select id from Cinema where description='boring')
 order by rating desc;